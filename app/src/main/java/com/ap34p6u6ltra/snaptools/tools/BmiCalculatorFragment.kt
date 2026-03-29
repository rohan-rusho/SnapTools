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
import com.ap34p6u6ltra.snaptools.databinding.FragmentBmiCalculatorBinding
import java.util.*

class BmiCalculatorFragment : Fragment() {
    private var _binding: FragmentBmiCalculatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentBmiCalculatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnCalculate.setOnClickListener {
            calculateBmi()
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val result = binding.tvBmiResult.text.toString()
            val category = binding.tvBmiCategory.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("BMI Result", "BMI: $result ($category)")
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Result copied!", Toast.LENGTH_SHORT).show()
        }

        binding.resultActions.btnShare.setOnClickListener {
            val result = binding.tvBmiResult.text.toString()
            val category = binding.tvBmiCategory.text.toString()
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "My BMI Result via SnapTools: $result ($category)")
            }
            startActivity(Intent.createChooser(shareIntent, "Share Result"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.etHeight.text?.clear()
            binding.etWeight.text?.clear()
            binding.tvBmiResult.text = "0.0"
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun calculateBmi() {
        val heightStr = binding.etHeight.text.toString()
        val weightStr = binding.etWeight.text.toString()

        if (heightStr.isNotEmpty() && weightStr.isNotEmpty()) {
            val height = heightStr.toFloat() / 100
            val weight = weightStr.toFloat()
            val bmi = weight / (height * height)
            
            binding.tvBmiResult.text = String.format(Locale.getDefault(), "%.1f", bmi)
            binding.tvBmiCategory.text = getBmiCategory(bmi)
            binding.resultActions.layoutActions.visibility = View.VISIBLE
        }
    }

    private fun getBmiCategory(bmi: Float): String {
        return when {
            bmi < 18.5 -> "Underweight"
            bmi < 25 -> "Normal"
            bmi < 30 -> "Overweight"
            else -> "Obese"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}