package com.example.noteapp.Adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.example.noteapp.Models.Note
import com.example.noteapp.R
import kotlin.random.Random

class NotesAdapter(
    private val context: Context,
    private val listener: NotesClickListener
) : RecyclerView.Adapter<NotesAdapter.NoteViewHolder>() {

    private val noteList = ArrayList<Note>()
    private val fullList = ArrayList<Note>()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        return NoteViewHolder(
            LayoutInflater.from(context).inflate(R.layout.list_item, parent, false)
        )
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = noteList[position]

        holder.title.text = note.title
        holder.textNote.text = note.notes
        holder.date.text = note.date

        holder.notes_layout.setCardBackgroundColor(
            holder.itemView.resources.getColor(randomColor(), null)
        )

        holder.notes_layout.setOnClickListener {
            listener.onItemClicked(note)
        }

        holder.notes_layout.setOnLongClickListener {
            listener.onLongItemClicked(note, holder.notes_layout)
            true
        }
    }

    override fun getItemCount(): Int = noteList.size

    fun updateList(newList: List<Note>) {
        fullList.clear()
        fullList.addAll(newList)

        noteList.clear()
        noteList.addAll(newList)
        notifyDataSetChanged()
    }

    fun filterList(search: String) {
        noteList.clear()
        for (item in fullList) {
            if (
                item.title?.contains(search, true) == true ||
                item.notes?.contains(search, true) == true
            ) {
                noteList.add(item)
            }
        }
        notifyDataSetChanged()
    }

    fun randomColor(): Int {
        val colors = listOf(
            R.color.noteColor1,
            R.color.noteColor2,
            R.color.noteColor3,
            R.color.noteColor4,
            R.color.noteColor5,
            R.color.noteColor6,
            R.color.noteColor7,
            R.color.noteColor8,
            R.color.noteColor9,
            R.color.noteColor10,
            R.color.noteColor11
        )
        return colors.random()
    }

    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val notes_layout: CardView = itemView.findViewById(R.id.cardView)
        val title: TextView = itemView.findViewById(R.id.title)
        val textNote: TextView = itemView.findViewById(R.id.note)
        val date: TextView = itemView.findViewById(R.id.date)
    }

    interface NotesClickListener {
        fun onItemClicked(note: Note)
        fun onLongItemClicked(note: Note, cardView: CardView)
    }
}
