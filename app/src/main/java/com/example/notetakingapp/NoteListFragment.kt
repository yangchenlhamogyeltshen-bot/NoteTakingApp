package com.example.notetakingapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notetakingapp.databinding.FragmentNoteListBinding

class NoteListFragment : Fragment() {

    private var _binding: FragmentNoteListBinding? = null
    private val binding get() = _binding!!

    private lateinit var noteAdapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNoteListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        binding.fabAddNote.setOnClickListener {
            val bundle = bundleOf("noteId" to -1)
            findNavController().navigate(R.id.action_noteListFragment_to_addEditNoteFragment, bundle)
        }

        displayNotes()
    }

    override fun onResume() {
        super.onResume()
        displayNotes()
    }

    private fun setupRecyclerView() {
        noteAdapter = NoteAdapter(
            onNoteClick = { note ->
                val bundle = bundleOf("noteId" to note.id)
                findNavController().navigate(R.id.action_noteListFragment_to_addEditNoteFragment, bundle)
            },
            onDeleteClick = { note ->
                showDeleteDialog(note)
            }
        )

        binding.recyclerViewNotes.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = noteAdapter
        }
    }

    private fun displayNotes() {
        val notes = NoteRepository.getNotes()
        noteAdapter.setNotes(notes)

        if (notes.isEmpty()) {
            binding.recyclerViewNotes.visibility = View.GONE
            binding.emptyState.visibility = View.VISIBLE
        } else {
            binding.recyclerViewNotes.visibility = View.VISIBLE
            binding.emptyState.visibility = View.GONE
        }
    }

    private fun showDeleteDialog(note: Note) {
        AlertDialog.Builder(requireContext())
            .setTitle(R.string.delete_note)
            .setMessage(R.string.delete_confirmation)
            .setNegativeButton(R.string.cancel, null)
            .setPositiveButton(R.string.delete) { _, _ ->
                NoteRepository.deleteNote(note.id)
                displayNotes()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
