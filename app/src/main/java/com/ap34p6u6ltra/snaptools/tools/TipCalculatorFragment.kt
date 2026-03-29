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
import com.ap34p6u6ltra.snaptools.databinding.FragmentTipCalculatorBinding
import java.util.*

class TipCalculatorFragment : Fragment() {
    private var _binding: FragmentTipCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTipCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnCalculate.setOnClickListener {
            calculateTip()
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val total = binding.tvTotalResult.text.toString()
            val tip = binding.tvTipAmount.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Tip Result", "Total: $total ($tip)")
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Result copied!", Toast.LENGTH_SHORT).show()
        }

        binding.resultActions.btnShare.setOnClickListener {
            val total = binding.tvTotalResult.text.toString()
            val tip = binding.tvTipAmount.text.toString()
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Shared via SnapTools: My total bill is $total ($tip)")
            }
            startActivity(Intent.createChooser(shareIntent, "Share Result"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.etBillAmount.text?.clear()
            binding.etTipPercent.text?.clear()
            binding.tvTotalResult.text = "$ 0.00"
            binding.tvTipAmount.text = "Tip: $ 0.00"
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun calculateTip() {
        val billStr = binding.etBillAmount.text.toString()
        val tipStr = binding.etTipPercent.text.toString()

        if (billStr.isNotEmpty() && tipStr.isNotEmpty()) {
            val bill = billStr.toDouble()
            val tipPercent = tipStr.toDouble()
            
            val tipAmount = (bill * tipPercent) / 100
            val totalAmount = bill + tipAmount
            
            binding.tvTipAmount.text = String.format(Locale.getDefault(), "Tip: $ %.2f", tipAmount)
            binding.tvTotalResult.text = String.format(Locale.getDefault(), "$ %.2f", totalAmount)
            binding.resultActions.layoutActions.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}