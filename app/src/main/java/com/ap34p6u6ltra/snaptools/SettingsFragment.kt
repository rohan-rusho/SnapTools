package com.ap34p6u6ltra.snaptools

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.view.HapticFeedbackConstants
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.ap34p6u6ltra.snaptools.data.AppDatabase
import com.ap34p6u6ltra.snaptools.databinding.FragmentSettingsBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            handleProfileImage(it)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupProfile()
        setupListeners()
    }

    private fun setupProfile() {
        val prefs = requireContext().getSharedPreferences("snap_prefs", Context.MODE_PRIVATE)
        binding.tvUserName.text = prefs.getString("user_name", "User")
        
        val imagePath = prefs.getString("profile_image_path", null)
        if (imagePath != null) {
            val file = File(imagePath)
            if (file.exists()) {
                val bitmap = BitmapFactory.decodeFile(file.absolutePath)
                if (bitmap != null) {
                    binding.ivProfilePic.setImageBitmap(bitmap)
                    binding.ivProfilePic.imageTintList = null
                }
            }
        } else {
            binding.ivProfilePic.setImageResource(R.drawable.ic_profile)
            binding.ivProfilePic.imageTintList = ColorStateList.valueOf(
                ContextCompat.getColor(requireContext(), R.color.text_primary)
            )
        }

        val installTime = try {
            requireContext().packageManager.getPackageInfo(requireContext().packageName, 0).firstInstallTime
        } catch (e: Exception) {
            System.currentTimeMillis()
        }
        val sdf = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
        binding.tvJoinedDate.text = "Joined ${sdf.format(Date(installTime))}"
        
        binding.itemVibration.switchSetting.isChecked = prefs.getBoolean("vibration_enabled", true)
        binding.itemVibration.tvSettingTitle.text = "Vibration"
        
        binding.itemAppearance.tvSettingTitle.text = "Appearance"
        binding.itemAppearance.tvSettingValue.text = "System"
    }

    private fun setupListeners() {
        binding.btnEditName.setOnClickListener {
            performHapticFeedback()
            showEditNameDialog()
        }

        binding.cvProfilePic.setOnClickListener {
            performHapticFeedback()
            pickImage.launch("image/*")
        }

        binding.itemVibration.switchSetting.setOnCheckedChangeListener { _, isChecked ->
            performHapticFeedback()
            requireContext().getSharedPreferences("snap_prefs", Context.MODE_PRIVATE)
                .edit().putBoolean("vibration_enabled", isChecked).apply()
        }

        binding.itemAppearance.root.setOnClickListener {
            performHapticFeedback()
            Toast.makeText(requireContext(), "Appearance clicked", Toast.LENGTH_SHORT).show()
        }

        binding.itemResetData.root.setOnClickListener {
            performHapticFeedback()
            showResetConfirmation()
        }
    }

    private fun handleProfileImage(uri: Uri) {
        lifecycleScope.launch {
            val file = saveImageToInternalStorage(uri)
            if (file != null) {
                val bitmap = BitmapFactory.decodeFile(file.absolutePath)
                binding.ivProfilePic.setImageBitmap(bitmap)
                binding.ivProfilePic.imageTintList = null
                
                requireContext().getSharedPreferences("snap_prefs", Context.MODE_PRIVATE)
                    .edit().putString("profile_image_path", file.absolutePath).apply()
            } else {
                Toast.makeText(context, "Failed to save image", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private suspend fun saveImageToInternalStorage(uri: Uri): File? = withContext(Dispatchers.IO) {
        try {
            val inputStream = requireContext().contentResolver.openInputStream(uri)
            val file = File(requireContext().filesDir, "profile_pic.jpg")
            val outputStream = FileOutputStream(file)
            inputStream?.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }
            file
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    private fun showEditNameDialog() {
        val editText = EditText(requireContext())
        editText.setText(binding.tvUserName.text)
        
        AlertDialog.Builder(requireContext())
            .setTitle("Edit Name")
            .setView(editText)
            .setPositiveButton("Save") { _, _ ->
                val newName = editText.text.toString()
                if (newName.isNotEmpty()) {
                    binding.tvUserName.text = newName
                    requireContext().getSharedPreferences("snap_prefs", Context.MODE_PRIVATE)
                        .edit().putString("user_name", newName).apply()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showResetConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Reset All Data")
            .setMessage("Are you sure? This will delete all history and reset settings.")
            .setPositiveButton("Reset") { _, _ ->
                lifecycleScope.launch {
                    AppDatabase.getDatabase(requireContext()).historyDao().deleteAllHistory()
                    
                    val file = File(requireContext().filesDir, "profile_pic.jpg")
                    if (file.exists()) file.delete()
                    
                    requireContext().getSharedPreferences("snap_prefs", Context.MODE_PRIVATE).edit().clear().apply()
                    setupProfile()
                    Toast.makeText(context, "All data reset", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun performHapticFeedback() {
        val prefs = requireContext().getSharedPreferences("snap_prefs", Context.MODE_PRIVATE)
        if (prefs.getBoolean("vibration_enabled", true)) {
            view?.performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}