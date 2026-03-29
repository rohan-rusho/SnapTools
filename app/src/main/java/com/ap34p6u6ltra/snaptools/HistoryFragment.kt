package com.ap34p6u6ltra.snaptools

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.ap34p6u6ltra.snaptools.adapters.HistoryAdapter
import com.ap34p6u6ltra.snaptools.data.AppDatabase
import com.ap34p6u6ltra.snaptools.data.HistoryEntity
import com.ap34p6u6ltra.snaptools.databinding.FragmentHistoryBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HistoryFragment : Fragment() {
    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private lateinit var historyAdapter: HistoryAdapter
    private var allHistory = listOf<HistoryEntity>()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        setupListeners()
        observeHistory()
    }

    private fun setupRecyclerView() {
        historyAdapter = HistoryAdapter(emptyList()) { item ->
            val intent = Intent(requireContext(), HistoryDetailActivity::class.java).apply {
                putExtra("tool_name", item.toolName)
                putExtra("result", item.result)
                putExtra("timestamp", item.timestamp)
                putExtra("id", item.id)
            }
            startActivity(intent)
        }
        binding.rvHistory.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = historyAdapter
        }
    }

    private fun setupListeners() {
        binding.ivProfile.setOnClickListener {
            (activity as? MainActivity)?.navigateToSettings()
        }

        binding.btnClearHistory.setOnClickListener {
            showClearConfirmation()
        }

        binding.chipGroupHistoryFilters.setOnCheckedStateChangeListener { _, checkedIds ->
            filterHistory(checkedIds.firstOrNull())
        }
    }

    private fun filterHistory(checkedId: Int?) {
        val filtered = when (checkedId) {
            R.id.chipQrScans -> allHistory.filter { it.category == "QR" || it.toolName.contains("QR", true) }
            R.id.chipCalculations -> allHistory.filter { it.category == "Calculators" || it.category == "CALC" }
            else -> allHistory
        }
        historyAdapter.updateData(filtered)
    }

    private fun showClearConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Clear History")
            .setMessage("Are you sure you want to clear all history?")
            .setPositiveButton("Clear") { _, _ ->
                lifecycleScope.launch {
                    AppDatabase.getDatabase(requireContext()).historyDao().deleteAllHistory()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun observeHistory() {
        lifecycleScope.launch {
            AppDatabase.getDatabase(requireContext()).historyDao().getAllHistory()
                .collectLatest { historyList ->
                    allHistory = historyList
                    if (historyList.isEmpty()) {
                        binding.rvHistory.visibility = View.GONE
                        binding.emptyState.visibility = View.VISIBLE
                    } else {
                        binding.rvHistory.visibility = View.VISIBLE
                        binding.emptyState.visibility = View.GONE
                        historyAdapter.updateData(historyList)
                    }
                    
                    val hasQr = historyList.any { it.category == "QR" || it.toolName.contains("QR", true) }
                    val hasCalc = historyList.any { it.category == "Calculators" || it.category == "CALC" }
                    
                    binding.chipQrScans.visibility = if (hasQr) View.VISIBLE else View.GONE
                    binding.chipCalculations.visibility = if (hasCalc) View.VISIBLE else View.GONE
                }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}