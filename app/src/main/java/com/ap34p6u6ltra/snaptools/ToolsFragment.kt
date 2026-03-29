package com.ap34p6u6ltra.snaptools

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.ap34p6u6ltra.snaptools.adapters.ToolAdapter
import com.ap34p6u6ltra.snaptools.data.AppDatabase
import com.ap34p6u6ltra.snaptools.data.HistoryEntity
import com.ap34p6u6ltra.snaptools.data.Tool
import com.ap34p6u6ltra.snaptools.data.ToolCategory
import com.ap34p6u6ltra.snaptools.data.ToolProvider
import com.ap34p6u6ltra.snaptools.databinding.FragmentToolsBinding
import kotlinx.coroutines.launch

class ToolsFragment : Fragment() {
    private var _binding: FragmentToolsBinding? = null
    private val binding get() = _binding!!
    private lateinit var toolAdapter: ToolAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentToolsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupFilters()
        setupListeners()
        displayTools(ToolProvider.allTools)
    }

    private fun setupRecyclerView() {
        toolAdapter = ToolAdapter(emptyList()) { tool ->
            performHapticFeedback()
            openTool(tool)
        }
        binding.rvTools.apply {
            layoutManager = GridLayoutManager(context, 2)
            adapter = toolAdapter
        }
    }

    private fun openTool(tool: Tool) {
        saveToHistory(tool.name, "Used ${tool.name}", tool.category.displayName)
        val intent = Intent(requireContext(), ToolHostActivity::class.java).apply {
            putExtra("tool_id", tool.id)
            putExtra("tool_name", tool.name)
        }
        startActivity(intent)
    }

    private fun setupFilters() {
        binding.chipGroupFilters.setOnCheckedStateChangeListener { _, checkedIds ->
            performHapticFeedback()
            when (checkedIds.firstOrNull()) {
                R.id.chipAll -> displayTools(ToolProvider.allTools)
                R.id.chipMath -> displayTools(ToolProvider.getMathTools())
                R.id.chipProductivity -> displayTools(ToolProvider.getProductivityTools())
            }
        }
    }

    private fun setupListeners() {
        binding.ivProfile.setOnClickListener {
            performHapticFeedback()
            (activity as? MainActivity)?.navigateToSettings()
        }
        
        binding.btnSaveNote.setOnClickListener {
            val note = binding.etNote.text.toString()
            if (note.isNotEmpty()) {
                performHapticFeedback()
                saveToHistory("Quick Note", note, "Productivity")
                Toast.makeText(context, "Note saved to history", Toast.LENGTH_SHORT).show()
                binding.etNote.text.clear()
            }
        }

        binding.etSearch.setOnEditorActionListener { v, _, _ ->
            val query = v.text.toString()
            if (query.isNotEmpty()) {
                performHapticFeedback()
                val filtered = ToolProvider.allTools.filter { 
                    it.name.contains(query, ignoreCase = true) || it.description.contains(query, ignoreCase = true)
                }
                displayTools(filtered)
            } else {
                displayTools(ToolProvider.allTools)
            }
            true
        }
    }

    private fun saveToHistory(toolName: String, result: String, category: String) {
        lifecycleScope.launch {
            try {
                val db = AppDatabase.getDatabase(requireContext())
                db.historyDao().insertHistory(
                    HistoryEntity(
                        toolName = toolName,
                        result = result,
                        timestamp = System.currentTimeMillis(),
                        category = category
                    )
                )
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private fun performHapticFeedback() {
        val prefs = requireContext().getSharedPreferences("snap_prefs", Context.MODE_PRIVATE)
        if (prefs.getBoolean("vibration_enabled", true)) {
            view?.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
        }
    }

    private fun displayTools(tools: List<Tool>) {
        toolAdapter.updateTools(tools)
        binding.cvQuickNotes.visibility = if (tools.size == ToolProvider.allTools.size) View.VISIBLE else View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}