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
import com.ap34p6u6ltra.snaptools.databinding.FragmentCurrencyConverterBinding
import java.util.*

class CurrencyConverterFragment : Fragment() {
    private var _binding: FragmentCurrencyConverterBinding? = null
    private val binding get() = _binding!!

    private val currencies = listOf("USD", "EUR", "GBP", "JPY", "INR", "CAD", "AUD", "AED", "SAR")
    private val rates = mapOf(
        "USD" to 1.0,
        "EUR" to 0.92,
        "GBP" to 0.79,
        "JPY" to 150.5,
        "INR" to 83.0,
        "CAD" to 1.35,
        "AUD" to 1.52,
        "AED" to 3.67,
        "SAR" to 3.75
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCurrencyConverterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupSpinners()

        binding.btnConvert.setOnClickListener {
            val amountStr = binding.etAmount.text.toString()
            if (amountStr.isNotEmpty()) {
                val amount = amountStr.toDouble()
                val from = binding.spinnerFromCurrency.text.toString()
                val to = binding.spinnerToCurrency.text.toString()
                
                val result = performConversion(amount, from, to)
                binding.tvResult.text = String.format(Locale.getDefault(), "%.2f %s", result, to)
                binding.resultActions.layoutActions.visibility = View.VISIBLE
            }
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val result = binding.tvResult.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Currency Conversion", result)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Result copied!", Toast.LENGTH_SHORT).show()
        }

        binding.resultActions.btnShare.setOnClickListener {
            val result = binding.tvResult.text.toString()
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Currency Conversion: ${binding.etAmount.text} ${binding.spinnerFromCurrency.text} = $result")
            }
            startActivity(Intent.createChooser(shareIntent, "Share Result"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.etAmount.text?.clear()
            binding.tvResult.text = "0.00"
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, currencies)
        binding.spinnerFromCurrency.setAdapter(adapter)
        binding.spinnerToCurrency.setAdapter(adapter)
        
        binding.spinnerFromCurrency.setText("USD", false)
        binding.spinnerToCurrency.setText("EUR", false)
    }

    private fun performConversion(amount: Double, from: String, to: String): Double {
        val fromRate = rates[from] ?: 1.0
        val toRate = rates[to] ?: 1.0
        return (amount / fromRate) * toRate
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}