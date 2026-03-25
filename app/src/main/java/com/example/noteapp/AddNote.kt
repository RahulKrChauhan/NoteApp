package com.example.noteapp

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.noteapp.Models.Note
import com.example.noteapp.databinding.ActivityAddNoteBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class AddNote : AppCompatActivity() {

    private lateinit var binding: ActivityAddNoteBinding
    private var oldNote: Note? = null
    private var isUpdate = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAddNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Back button
        binding.imgBackArrow.setOnClickListener {
            onBackPressedDispatcher.onBackPressed()
        }

        // Check update case
        oldNote = intent.getSerializableExtra("current_note") as? Note
        oldNote?.let {
            isUpdate = true
            binding.editTextTitle.setText(it.title)
            binding.editTextNote.setText(it.notes)
        }

        // Save note
        binding.imgCheckArrow.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = binding.editTextTitle.text.toString().trim()
        val noteDesc = binding.editTextNote.text.toString().trim()

        if (title.isEmpty() && noteDesc.isEmpty()) {
            Toast.makeText(this, "Please enter some data", Toast.LENGTH_SHORT).show()
            return
        }

        val formatter = SimpleDateFormat("EEE, d MMM yyyy HH:mm a", Locale.getDefault())
        val date = formatter.format(Date())

        val note = if (isUpdate) {
            Note(oldNote!!.id, title, noteDesc, date)
        } else {
            Note(null, title, noteDesc, date)
        }

        val intent = Intent().apply {
            putExtra("note", note)
        }

        setResult(Activity.RESULT_OK, intent)
        finish()
    }
}
