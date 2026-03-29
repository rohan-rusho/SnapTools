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
import com.ap34p6u6ltra.snaptools.data.AppDatabase
import com.ap34p6u6ltra.snaptools.data.HistoryEntity
import com.ap34p6u6ltra.snaptools.data.Tool
import com.ap34p6u6ltra.snaptools.data.ToolCategory
import com.ap34p6u6ltra.snaptools.data.ToolProvider
import com.ap34p6u6ltra.snaptools.databinding.FragmentDashboardBinding
import com.ap34p6u6ltra.snaptools.databinding.ItemToolHorizontalBinding
import kotlinx.coroutines.launch

class DashboardFragment : Fragment() {
    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupUI()
        setupListeners()
    }

    private fun setupUI() {
        val converters = ToolProvider.getToolsByCategory(ToolCategory.CONVERTERS)
        val utilities = ToolProvider.getToolsByCategory(ToolCategory.UTILITY)
        val calculators = ToolProvider.getToolsByCategory(ToolCategory.CALCULATORS)

        binding.tvConverterCount.text = "${converters.size} TOOLS"
        binding.tvUtilityCount.text = "${utilities.size} TOOLS"
        binding.tvCalcCount.text = "${calculators.size} TOOLS"

        populateToolContainer(binding.containerConverters, converters.take(3))
        populateToolContainer(binding.containerUtility, utilities.take(3))
        populateToolContainer(binding.containerCalculators, calculators.take(3))
    }

    private fun populateToolContainer(container: ViewGroup, tools: List<Tool>) {
        container.removeAllViews()
        tools.forEachIndexed { index, tool ->
            val itemBinding = ItemToolHorizontalBinding.inflate(layoutInflater, container, false)
            itemBinding.tvToolName.text = tool.name
            itemBinding.tvToolDesc.text = tool.description
            itemBinding.ivToolIcon.setImageResource(tool.icon)
            
            itemBinding.root.setOnClickListener {
                performHapticFeedback()
                openTool(tool)
            }
            
            container.addView(itemBinding.root)
            
            if (index < tools.size - 1) {
                val divider = View(context)
                val params = ViewGroup.MarginLayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 1)
                params.setMargins(64, 0, 16, 0)
                divider.layoutParams = params
                divider.setBackgroundColor(resources.getColor(R.color.divider, null))
                container.addView(divider)
            }
        }
    }

    private fun openTool(tool: Tool) {
        saveToHistory(tool.name, "Launched ${tool.name}", tool.category.displayName)
        val intent = Intent(requireContext(), ToolHostActivity::class.java).apply {
            putExtra("tool_id", tool.id)
            putExtra("tool_name", tool.name)
        }
        startActivity(intent)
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

    private fun setupListeners() {
        binding.ivProfile.setOnClickListener {
            performHapticFeedback()
            (activity as? MainActivity)?.navigateToSettings()
        }
        
        binding.etSearch.setOnEditorActionListener { v, _, _ ->
            val query = v.text.toString()
            if (query.isNotEmpty()) {
                performHapticFeedback()
                (activity as? MainActivity)?.navigateToTools(query)
            }
            true
        }

        binding.cvPaletteBanner.setOnClickListener {
            performHapticFeedback()
            val intent = Intent(requireContext(), ToolHostActivity::class.java).apply {
                putExtra("tool_id", "color_picker")
                putExtra("tool_name", "Color Picker")
            }
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}