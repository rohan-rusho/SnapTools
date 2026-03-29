package com.ap34p6u6ltra.snaptools.tools

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.ap34p6u6ltra.snaptools.databinding.FragmentQrGeneratorBinding
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder

class QrGeneratorFragment : Fragment() {
    private var _binding: FragmentQrGeneratorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentQrGeneratorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGenerate.setOnClickListener {
            val input = binding.etQrInput.text.toString()
            if (input.isNotEmpty()) {
                generateQrCode(input)
            } else {
                Toast.makeText(context, "Please enter some text or a link", Toast.LENGTH_SHORT).show()
            }
        }

        binding.resultActions.btnCopy.setOnClickListener {
            val result = binding.etQrInput.text.toString()
            val clipboard = requireContext().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("QR Text", result)
            clipboard.setPrimaryClip(clip)
            Toast.makeText(context, "Text copied!", Toast.LENGTH_SHORT).show()
        }

        binding.resultActions.btnShare.setOnClickListener {
            val result = binding.etQrInput.text.toString()
            val intent = Intent().apply {
                action = Intent.ACTION_SEND
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, "Shared via SnapTools: $result")
            }
            startActivity(Intent.createChooser(intent, "Share QR Data"))
        }

        binding.resultActions.btnResetTool.setOnClickListener {
            binding.etQrInput.text?.clear()
            binding.cvQrResult.visibility = View.GONE
            binding.resultActions.layoutActions.visibility = View.GONE
        }
    }

    private fun generateQrCode(text: String) {
        try {
            val barcodeEncoder = BarcodeEncoder()
            val bitmap: Bitmap = barcodeEncoder.encodeBitmap(text, BarcodeFormat.QR_CODE, 512, 512)
            binding.ivQrCode.setImageBitmap(bitmap)
            binding.ivQrCode.imageTintList = null // Remove any tint to show actual QR
            binding.cvQrResult.visibility = View.VISIBLE
            binding.resultActions.layoutActions.visibility = View.VISIBLE
            Toast.makeText(context, "QR Code Generated", Toast.LENGTH_SHORT).show()
        } catch (e: Exception) {
            e.printStackTrace()
            Toast.makeText(context, "Error generating QR code", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}