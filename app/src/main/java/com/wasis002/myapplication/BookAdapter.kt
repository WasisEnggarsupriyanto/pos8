package com.wasis002.myapplication

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class BookAdapter(
    private var books: MutableList<Book>,
    private val onBookClick: (Book) -> Unit,
    private val onBookDelete: (Book) -> Unit,
    private val onBookChecked: (Book, Boolean) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val cbTask: CheckBox = itemView.findViewById(R.id.cbTask)
        private val tvTaskTitle: TextView = itemView.findViewById(R.id.tvTaskTitle)
        private val tvTaskDescription: TextView = itemView.findViewById(R.id.tvTaskDescription)
        private val tvTaskDeadline: TextView = itemView.findViewById(R.id.tvTaskDeadline)
        private val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)

        fun bind(book: Book) {
            // Set checkbox state berdasarkan properti isCompleted
            cbTask.isChecked = book.isCompleted
            tvTaskTitle.text = book.title

            // Tampilkan author (penulis)
            if (book.author.isNotEmpty()) {
                tvTaskDescription.visibility = View.VISIBLE
                tvTaskDescription.text = "Penulis: ${book.author}"
            } else {
                tvTaskDescription.visibility = View.GONE
            }

            // Tampilkan year (tahun terbit)
            if (book.year.isNotEmpty()) {
                tvTaskDeadline.visibility = View.VISIBLE
                tvTaskDeadline.text = "Tahun: ${book.year}"
            } else {
                tvTaskDeadline.visibility = View.GONE
            }

            // Apply strikethrough dan transparency jika completed
            applyCompletedStyle(book.isCompleted)

            // Click listener untuk checkbox
            cbTask.setOnCheckedChangeListener { _, isChecked ->
                book.isCompleted = isChecked
                applyCompletedStyle(isChecked)
                onBookChecked(book, isChecked)
            }

            // Click listener untuk item (untuk edit)
            itemView.setOnClickListener {
                onBookClick(book)
            }

            // Click listener untuk delete button
            btnDelete.setOnClickListener {
                onBookDelete(book)
            }
        }

        private fun applyCompletedStyle(isCompleted: Boolean) {
            if (isCompleted) {
                // Tambahkan strikethrough
                tvTaskTitle.paintFlags = tvTaskTitle.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                // Kurangi opacity
                tvTaskTitle.alpha = 0.5f
                tvTaskDescription.alpha = 0.5f
                tvTaskDeadline.alpha = 0.5f
            } else {
                // Hapus strikethrough
                tvTaskTitle.paintFlags = tvTaskTitle.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                // Kembalikan opacity normal
                tvTaskTitle.alpha = 1.0f
                tvTaskDescription.alpha = 1.0f
                tvTaskDeadline.alpha = 1.0f
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        holder.bind(books[position])
    }

    override fun getItemCount(): Int = books.size

    fun updateBooks(newBooks: MutableList<Book>) {
        books = newBooks
        notifyDataSetChanged()
    }

    fun removeBook(book: Book) {
        val position = books.indexOf(book)
        if (position != -1) {
            books.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    // Method untuk sorting: completed tasks ke bawah
    fun sortBooksByCompletion() {
        books.sortBy { it.isCompleted }
        notifyDataSetChanged()
    }
}