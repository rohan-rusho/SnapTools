package com.ap34p6u6ltra.snaptools.tools

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.ap34p6u6ltra.snaptools.databinding.FragmentPercentageCalculatorBinding
import java.util.*

class PercentageCalculatorFragment : Fragment() {
    private var _binding: FragmentPercentageCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPercentageCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnCalculate.setOnClickListener {
            calculatePercentage()
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val result = binding.tvResult.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Percentage Result", "Result: $result")
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Result copied!", Toast.LENGTH_SHORT).show()
        }

        binding.resultActions.btnShare.setOnClickListener {
            val result = binding.tvResult.text.toString()
            val intent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Percentage calculation via SnapTools: $result")
            }
            startActivity(Intent.createChooser(intent, "Share Result"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.etTotal.text?.clear()
            binding.etPercentage.text?.clear()
            binding.tvResult.text = "0.00"
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun calculatePercentage() {
        val totalStr = binding.etTotal.text.toString()
        val percentStr = binding.etPercentage.text.toString()

        if (totalStr.isNotEmpty() && percentStr.isNotEmpty()) {
            val total = totalStr.toDouble()
            val percent = percentStr.toDouble()
            val result = (total * percent) / 100
            
            binding.tvResult.text = String.format(Locale.getDefault(), "%.2f", result)
            binding.resultActions.layoutActions.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}