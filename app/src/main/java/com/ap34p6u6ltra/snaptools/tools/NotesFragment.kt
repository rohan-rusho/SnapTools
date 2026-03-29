package com.ap34p6u6ltra.snaptools.tools

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.ap34p6u6ltra.snaptools.data.AppDatabase
import com.ap34p6u6ltra.snaptools.data.HistoryEntity
import com.ap34p6u6ltra.snaptools.databinding.FragmentNotesBinding
import kotlinx.coroutines.launch

class NotesFragment : Fragment() {
    private var _binding: FragmentNotesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSaveNote.setOnClickListener {
            val content = binding.etNoteContent.text.toString()
            if (content.isNotEmpty()) {
                saveNoteToHistory(content)
            } else {
                Toast.makeText(context, "Note is empty", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnClearNote.setOnClickListener {
            binding.etNoteContent.text.clear()
        }
    }

    private fun saveNoteToHistory(content: String) {
        lifecycleScope.launch {
            try {
                val db = AppDatabase.getDatabase(requireContext())
                db.historyDao().insertHistory(
                    HistoryEntity(
                        toolName = "Quick Note",
                        result = content,
                        timestamp = System.currentTimeMillis(),
                        category = "Productivity"
                    )
                )
                Toast.makeText(context, "Note saved to history!", Toast.LENGTH_SHORT).show()
                binding.etNoteContent.text.clear()
            } catch (e: Exception) {
                Toast.makeText(context, "Error saving note", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}