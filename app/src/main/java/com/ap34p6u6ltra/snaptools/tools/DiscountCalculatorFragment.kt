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
import com.ap34p6u6ltra.snaptools.databinding.FragmentDiscountCalculatorBinding
import java.util.*

class DiscountCalculatorFragment : Fragment() {
    private var _binding: FragmentDiscountCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDiscountCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnCalculate.setOnClickListener {
            calculateDiscount()
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val result = binding.tvResult.text.toString()
            val savings = binding.tvSavings.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Discount Result", "Final Price: $result ($savings)")
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Result copied!", Toast.LENGTH_SHORT).show()
        }

        binding.resultActions.btnShare.setOnClickListener {
            val result = binding.tvResult.text.toString()
            val savings = binding.tvSavings.text.toString()
            val intent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "I calculated my savings with SnapTools! Final Price: $result. $savings")
            }
            startActivity(Intent.createChooser(intent, "Share Savings"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.etPrice.text?.clear()
            binding.etDiscount.text?.clear()
            binding.tvResult.text = "0.00"
            binding.tvSavings.text = "You save: 0.00"
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun calculateDiscount() {
        val priceStr = binding.etPrice.text.toString()
        val discountStr = binding.etDiscount.text.toString()

        if (priceStr.isNotEmpty() && discountStr.isNotEmpty()) {
            val price = priceStr.toDouble()
            val discount = discountStr.toDouble()
            
            val savings = (price * discount) / 100
            val finalPrice = price - savings
            
            binding.tvResult.text = String.format(Locale.getDefault(), "%.2f", finalPrice)
            binding.tvSavings.text = String.format(Locale.getDefault(), "You save: %.2f", savings)
            binding.resultActions.layoutActions.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}