package com.example.notetakingapp

object NoteRepository {

    private val notes = mutableListOf<Note>()

    private var nextId = 1

    fun getNotes(): List<Note> {
        return notes
    }

    fun getNoteById(id: Int): Note? {
        return notes.find { it.id == id }
    }

    fun addNote(title: String, content: String) {

        val note = Note(
            id = nextId,
            title = title,
            content = content
        )

        notes.add(note)
        nextId++
    }

    fun updateNote(
        id: Int,
        title: String,
        content: String
    ) {

        val note = getNoteById(id)

        if (note != null) {
            note.title = title
            note.content = content
        }
    }

    fun deleteNote(id: Int) {
        notes.removeAll { it.id == id }
    }
}
