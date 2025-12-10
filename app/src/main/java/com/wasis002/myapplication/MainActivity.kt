package com.wasis002.myapplication

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var rvTasks: RecyclerView
    private lateinit var fabAddTask: FloatingActionButton
    private lateinit var emptyState: View
    private lateinit var bookAdapter: BookAdapter
    private val bookList = mutableListOf<Book>()
    private lateinit var dialogHelper: AddBookDialog

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupRecyclerView()
        setupListeners()
        updateEmptyState()
    }

    private fun initViews() {
        rvTasks = findViewById(R.id.rvTasks)
        fabAddTask = findViewById(R.id.fabAddTask)
        emptyState = findViewById(R.id.emptyState)
        dialogHelper = AddBookDialog(this)
    }

    private fun setupRecyclerView() {
        bookAdapter = BookAdapter(
            books = bookList,
            onBookClick = { book ->
                dialogHelper.showEditDialog(book) { updatedBook ->
                    val position = bookList.indexOf(updatedBook)
                    if (position != -1) {
                        bookAdapter.notifyItemChanged(position)
                    }
                }
            },
            onBookDelete = { book ->
                deleteBook(book)
            },
            onBookChecked = { book, isChecked ->
                // Sort list: uncompleted di atas, completed di bawah
                sortBooks()
            }
        )

        rvTasks.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = bookAdapter
        }
    }

    private fun setupListeners() {
        fabAddTask.setOnClickListener {
            dialogHelper.showAddDialog { newBook ->
                bookList.add(newBook)
                // Sort setelah menambah book baru
                sortBooks()
                updateEmptyState()
            }
        }
    }

    private fun deleteBook(book: Book) {
        bookAdapter.removeBook(book)
        updateEmptyState()
        Toast.makeText(this, "Buku dihapus", Toast.LENGTH_SHORT).show()
    }

    private fun sortBooks() {

        bookList.sortBy { it.isCompleted }
        bookAdapter.updateBooks(bookList)
    }

    private fun updateEmptyState() {
        if (bookList.isEmpty()) {
            emptyState.visibility = View.VISIBLE
            rvTasks.visibility = View.GONE
        } else {
            emptyState.visibility = View.GONE
            rvTasks.visibility = View.VISIBLE
        }
    }
}