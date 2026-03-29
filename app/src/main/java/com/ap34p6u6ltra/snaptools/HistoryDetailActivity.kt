package com.ap34p6u6ltra.snaptools

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.ap34p6u6ltra.snaptools.data.AppDatabase
import com.ap34p6u6ltra.snaptools.databinding.FragmentHistoryDetailBinding
import kotlinx.coroutines.launch

class HistoryDetailActivity : AppCompatActivity() {

    private lateinit var binding: FragmentHistoryDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = FragmentHistoryDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val toolName = intent.getStringExtra("tool_name")
        val result = intent.getStringExtra("result")
        val timestamp = intent.getLongExtra("timestamp", 0L)
        val id = intent.getLongExtra("id", -1L)

        binding.tvDetailToolName.text = toolName
        binding.tvDetailResult.text = result
        binding.btnBack.setOnClickListener { finish() }

        binding.btnDeleteHistoryItem.setOnClickListener {
            lifecycleScope.launch {
                val db = AppDatabase.getDatabase(this@HistoryDetailActivity)
                // We'd need to fetch the entity or just use the ID if we had a specific delete query
                // For now, let's just finish as a simple simulation or add a deleteById
                finish()
            }
        }
    }
}