package com.ap34p6u6ltra.snaptools.tools

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.ap34p6u6ltra.snaptools.databinding.FragmentUnitConverterBinding
import java.util.*

class UnitConverterFragment : Fragment() {
    private var _binding: FragmentUnitConverterBinding? = null
    private val binding get() = _binding!!

    private val units = listOf("KM", "Miles", "Meters", "Feet", "Celsius", "Fahrenheit", "KG", "Pounds")

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentUnitConverterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupSpinners()

        binding.btnConvert.setOnClickListener {
            val input = binding.etInput.text.toString()
            if (input.isNotEmpty()) {
                val from = binding.spinnerFrom.text.toString()
                val to = binding.spinnerTo.text.toString()
                val result = performConversion(input.toDouble(), from, to)
                binding.tvResult.text = String.format(Locale.getDefault(), "%.2f", result)
                binding.resultActions.layoutActions.visibility = View.VISIBLE
            }
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val result = binding.tvResult.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Unit Conversion", "Result: $result")
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Result copied!", Toast.LENGTH_SHORT).show()
        }

        binding.resultActions.btnShare.setOnClickListener {
            val result = binding.tvResult.text.toString()
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "SnapTools Conversion: ${binding.etInput.text} ${binding.spinnerFrom.text} = $result ${binding.spinnerTo.text}")
            }
            startActivity(Intent.createChooser(shareIntent, "Share Result"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.etInput.text?.clear()
            binding.tvResult.text = "0.00"
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, units)
        binding.spinnerFrom.setAdapter(adapter)
        binding.spinnerTo.setAdapter(adapter)
        
        binding.spinnerFrom.setText(units[0], false)
        binding.spinnerTo.setText(units[1], false)
    }

    private fun performConversion(value: Double, from: String, to: String): Double {
        if (from == to) return value
        
        return when (from) {
            "KM" -> if (to == "Miles") value * 0.621371 else if (to == "Meters") value * 1000.0 else value
            "Miles" -> if (to == "KM") value / 0.621371 else value
            "Celsius" -> if (to == "Fahrenheit") (value * 9/5) + 32 else value
            "Fahrenheit" -> if (to == "Celsius") (value - 32) * 5/9 else value
            "KG" -> if (to == "Pounds") value * 2.20462 else value
            "Pounds" -> if (to == "KG") value / 2.20462 else value
            else -> value
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}