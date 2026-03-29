package com.ap34p6u6ltra.snaptools

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.ap34p6u6ltra.snaptools.databinding.ActivityToolHostBinding
import com.ap34p6u6ltra.snaptools.tools.*

class ToolHostActivity : AppCompatActivity() {

    private lateinit var binding: ActivityToolHostBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityToolHostBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val toolId = intent.getStringExtra("tool_id")
        val toolName = intent.getStringExtra("tool_name")

        binding.tvToolTitle.text = toolName ?: "Tool"
        binding.btnBack.setOnClickListener { finish() }

        if (savedInstanceState == null) {
            val fragment = getFragmentForTool(toolId)
            supportFragmentManager.beginTransaction()
                .replace(R.id.toolContainer, fragment)
                .commit()
        }
    }

    private fun getFragmentForTool(toolId: String?): Fragment {
        return when (toolId) {
            "unit_conv" -> UnitConverterFragment()
            "stopwatch" -> StopwatchFragment()
            "bmi_calc" -> BmiCalculatorFragment()
            "currency_conv" -> CurrencyConverterFragment()
            "password_gen" -> PasswordGeneratorFragment()
            "color_picker" -> ColorPickerFragment()
            "qr_gen" -> QrGeneratorFragment()
            "time_conv" -> TimeConverterFragment()
            "percentage" -> PercentageCalculatorFragment()
            "discount" -> DiscountCalculatorFragment()
            "tip_calc" -> TipCalculatorFragment()
            "notes" -> NotesFragment()
            else -> UnitConverterFragment()
        }
    }
}