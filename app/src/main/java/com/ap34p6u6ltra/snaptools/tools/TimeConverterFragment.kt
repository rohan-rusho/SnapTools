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
import com.ap34p6u6ltra.snaptools.databinding.FragmentTimeConverterBinding
import java.util.*

class TimeConverterFragment : Fragment() {
    private var _binding: FragmentTimeConverterBinding? = null
    private val binding get() = _binding!!

    private val zones = listOf(
        "GMT-12", "GMT-11", "GMT-10", "GMT-9", "GMT-8", "GMT-7", "GMT-6", "GMT-5",
        "GMT-4", "GMT-3", "GMT-2", "GMT-1", "GMT+0", "GMT+1", "GMT+2", "GMT+3",
        "GMT+4", "GMT+5", "GMT+6", "GMT+7", "GMT+8", "GMT+9", "GMT+10", "GMT+11", "GMT+12"
    )

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentTimeConverterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupSpinners()

        binding.btnConvertTime.setOnClickListener {
            convertTime()
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val result = binding.tvConvertedTime.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Time Conversion", result)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Result copied!", Toast.LENGTH_SHORT).show()
        }

        binding.resultActions.btnShare.setOnClickListener {
            val result = binding.tvConvertedTime.text.toString()
            val from = binding.spinnerFromZone.text.toString()
            val to = binding.spinnerToZone.text.toString()
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Time Conversion: ${binding.etTimeInput.text} ($from) = $result ($to)")
            }
            startActivity(Intent.createChooser(shareIntent, "Share Time"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.etTimeInput.text?.clear()
            binding.tvConvertedTime.text = "00:00"
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun setupSpinners() {
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, zones)
        binding.spinnerFromZone.setAdapter(adapter)
        binding.spinnerToZone.setAdapter(adapter)
        
        binding.spinnerFromZone.setText("GMT+0", false)
        binding.spinnerToZone.setText("GMT+5", false)
    }

    private fun convertTime() {
        val input = binding.etTimeInput.text.toString()
        if (!input.contains(":")) {
            Toast.makeText(context, "Enter time in HH:mm format", Toast.LENGTH_SHORT).show()
            return
        }

        val fromZone = binding.spinnerFromZone.text.toString()
        val toZone = binding.spinnerToZone.text.toString()

        val fromOffset = fromZone.replace("GMT", "").toIntOrNull() ?: 0
        val toOffset = toZone.replace("GMT", "").toIntOrNull() ?: 0

        val parts = input.split(":")
        val hour = parts[0].toIntOrNull() ?: 0
        val minute = parts[1].toIntOrNull() ?: 0

        var resultHour = hour - fromOffset + toOffset
        while (resultHour < 0) resultHour += 24
        while (resultHour >= 24) resultHour -= 24

        binding.tvConvertedTime.text = String.format(Locale.getDefault(), "%02d:%02d", resultHour, minute)
        binding.resultActions.layoutActions.visibility = View.VISIBLE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}