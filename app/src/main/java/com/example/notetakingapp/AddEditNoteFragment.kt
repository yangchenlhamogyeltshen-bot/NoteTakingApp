package com.example.notetakingapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.notetakingapp.databinding.FragmentAddEditNoteBinding

class AddEditNoteFragment : Fragment() {

    private var _binding: FragmentAddEditNoteBinding? = null
    private val binding get() = _binding!!

    private var existingNote: Note? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddEditNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val noteId = arguments?.getInt("noteId") ?: -1
        loadNote(noteId)

        binding.buttonSave.setOnClickListener {
            saveNote()
        }

        binding.buttonCancel.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun loadNote(noteId: Int) {
        if (noteId == -1) {
            binding.textViewTitle.text = getString(R.string.add_note)
        } else {
            existingNote = NoteRepository.getNoteById(noteId)
            existingNote?.let { note ->
                binding.textViewTitle.text = getString(R.string.edit_note)
                binding.editTextTitle.setText(note.title)
                binding.editTextContent.setText(note.content)
            }
        }
    }

    private fun saveNote() {
        val title = binding.editTextTitle.text?.toString()?.trim() ?: ""
        val content = binding.editTextContent.text?.toString()?.trim() ?: ""

        var valid = true

        if (title.isEmpty()) {
            binding.titleInputLayout.error = getString(R.string.title_required)
            valid = false
        } else {
            binding.titleInputLayout.error = null
        }

        if (content.isEmpty()) {
            binding.contentInputLayout.error = getString(R.string.content_required)
            valid = false
        } else {
            binding.contentInputLayout.error = null
        }

        if (!valid) return

        if (existingNote == null) {
            NoteRepository.addNote(title, content)
        } else {
            NoteRepository.updateNote(existingNote!!.id, title, content)
        }

        findNavController().navigateUp()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
