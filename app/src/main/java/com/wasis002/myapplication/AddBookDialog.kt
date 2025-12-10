package com.wasis002.myapplication

import android.app.DatePickerDialog
import android.app.Dialog
import android.content.Context
import android.view.Window
import android.view.WindowManager
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.*

class AddBookDialog(private val context: Context) {

    fun showAddDialog(onBookAdded: (Book) -> Unit) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.upload_dialog)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // SET LEBAR DIALOG LEBIH BESAR
        dialog.window?.setLayout(
            (context.resources.displayMetrics.widthPixels * 0.85).toInt(),
            WindowManager.LayoutParams.WRAP_CONTENT
        )

        val tvDialogTitle = dialog.findViewById<TextView>(R.id.tvDialogTitle)
        val etTaskTitle = dialog.findViewById<TextInputEditText>(R.id.etTaskTitle)
        val etTaskDescription = dialog.findViewById<TextInputEditText>(R.id.etTaskDescription)
        val etTaskDeadline = dialog.findViewById<TextInputEditText>(R.id.etTaskDeadline)
        val btnCancel = dialog.findViewById<Button>(R.id.btnCancel)
        val btnSave = dialog.findViewById<Button>(R.id.btnSave)

        tvDialogTitle.text = "Tambah Buku Baru"

        // Setup date picker untuk field year/deadline
        etTaskDeadline.isFocusable = false
        etTaskDeadline.isClickable = true
        etTaskDeadline.setOnClickListener {
            showDatePicker { date ->
                etTaskDeadline.setText(date)
            }
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnSave.setOnClickListener {
            val title = etTaskTitle.text.toString().trim()
            val author = etTaskDescription.text.toString().trim()
            val year = etTaskDeadline.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(context, "Judul buku tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (author.isEmpty()) {
                Toast.makeText(context, "Penulis tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (year.isEmpty()) {
                Toast.makeText(context, "Tahun terbit tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newBook = Book(
                id = UUID.randomUUID().toString(),
                title = title,
                author = author,
                year = year,
                description = ""
            )

            onBookAdded(newBook)
            dialog.dismiss()
            Toast.makeText(context, "Buku berhasil ditambahkan", Toast.LENGTH_SHORT).show()
        }

        dialog.show()
    }

    fun showEditDialog(book: Book, onBookUpdated: (Book) -> Unit) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setContentView(R.layout.upload_dialog)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)

        // SET LEBAR DIALOG LEBIH BESAR
        dialog.window?.setLayout(
            (context.resources.displayMetrics.widthPixels * 0.85).toInt(),
            WindowManager.LayoutParams.WRAP_CONTENT
        )

        val tvDialogTitle = dialog.findViewById<TextView>(R.id.tvDialogTitle)
        val etTaskTitle = dialog.findViewById<TextInputEditText>(R.id.etTaskTitle)
        val etTaskDescription = dialog.findViewById<TextInputEditText>(R.id.etTaskDescription)
        val etTaskDeadline = dialog.findViewById<TextInputEditText>(R.id.etTaskDeadline)
        val btnCancel = dialog.findViewById<Button>(R.id.btnCancel)
        val btnSave = dialog.findViewById<Button>(R.id.btnSave)

        // Set dialog title and populate fields
        tvDialogTitle.text = "Edit Buku"
        etTaskTitle.setText(book.title)
        etTaskDescription.setText(book.author)
        etTaskDeadline.setText(book.year)

        // Setup date picker untuk field year/deadline
        etTaskDeadline.isFocusable = false
        etTaskDeadline.isClickable = true
        etTaskDeadline.setOnClickListener {
            showDatePicker { date ->
                etTaskDeadline.setText(date)
            }
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        btnSave.setOnClickListener {
            val title = etTaskTitle.text.toString().trim()
            val author = etTaskDescription.text.toString().trim()
            val year = etTaskDeadline.text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(context, "Judul buku tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (author.isEmpty()) {
                Toast.makeText(context, "Penulis tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (year.isEmpty()) {
                Toast.makeText(context, "Tahun terbit tidak boleh kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Update book
            book.title = title
            book.author = author
            book.year = year

            onBookUpdated(book)
            dialog.dismiss()
            Toast.makeText(context, "Buku berhasil diperbarui", Toast.LENGTH_SHORT).show()
        }

        dialog.show()
    }

    private fun showDatePicker(onDateSelected: (String) -> Unit) {
        val calendar = Calendar.getInstance()

        val datePickerDialog = DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                val selectedDate = Calendar.getInstance()
                selectedDate.set(year, month, dayOfMonth)

                // Format: d/M/yyyy (contoh: 8/12/2025)
                val dateFormat = SimpleDateFormat("d/M/yyyy", Locale.getDefault())
                onDateSelected(dateFormat.format(selectedDate.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )

        datePickerDialog.show()
    }
}