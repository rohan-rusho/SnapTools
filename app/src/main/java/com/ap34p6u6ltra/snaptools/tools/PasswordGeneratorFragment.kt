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
import com.ap34p6u6ltra.snaptools.databinding.FragmentPasswordGeneratorBinding
import kotlin.random.Random

class PasswordGeneratorFragment : Fragment() {
    private var _binding: FragmentPasswordGeneratorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPasswordGeneratorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.sliderLength.addOnChangeListener { _, value, _ ->
            binding.tvLengthLabel.text = "Password Length: ${value.toInt()}"
        }

        binding.btnGenerate.setOnClickListener {
            val length = binding.sliderLength.value.toInt()
            val password = generatePassword(length)
            binding.tvPassword.text = password
            binding.resultActions.layoutActions.visibility = View.VISIBLE
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val password = binding.tvPassword.text.toString()
            if (password != "********") {
                val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("Generated Password", password)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
            }
        }

        binding.resultActions.btnShare.setOnClickListener {
            val password = binding.tvPassword.text.toString()
            val intent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Generated Password: $password")
            }
            startActivity(Intent.createChooser(intent, "Share Password"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.tvPassword.text = "********"
            binding.sliderLength.value = 12f
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun generatePassword(length: Int): String {
        val chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()_+"
        return (1..length)
            .map { chars[Random.nextInt(chars.length)] }
            .joinToString("")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}