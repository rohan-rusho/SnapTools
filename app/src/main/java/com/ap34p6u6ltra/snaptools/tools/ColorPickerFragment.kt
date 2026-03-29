package com.ap34p6u6ltra.snaptools.tools

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.ap34p6u6ltra.snaptools.databinding.FragmentColorPickerBinding
import kotlin.random.Random

class ColorPickerFragment : Fragment() {
    private var _binding: FragmentColorPickerBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentColorPickerBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnGenerateColor.setOnClickListener {
            generateRandomColor()
        }

        binding.cvColorPreview.setOnClickListener {
            generateRandomColor()
        }

        binding.btnCopyHex.setOnClickListener {
            val hex = binding.tvHexCode.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Color Hex", hex)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Copied $hex to clipboard", Toast.LENGTH_SHORT).show()
        }
    }

    private fun generateRandomColor() {
        val color = Color.argb(255, Random.nextInt(256), Random.nextInt(256), Random.nextInt(256))
        val hex = String.format("#%06X", (0xFFFFFF and color))
        binding.cvColorPreview.setCardBackgroundColor(color)
        binding.tvHexCode.text = hex
        
        // Ensure text is visible on light/dark backgrounds
        val darkness = 1 - (0.299 * Color.red(color) + 0.587 * Color.green(color) + 0.114 * Color.blue(color)) / 255
        binding.tvHexCode.setTextColor(if (darkness < 0.5) Color.BLACK else Color.WHITE)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}