package com.ap34p6u6ltra.snaptools.data

import androidx.annotation.DrawableRes
import com.ap34p6u6ltra.snaptools.R

data class Tool(
    val id: String,
    val name: String,
    val description: String,
    val category: ToolCategory,
    @DrawableRes val icon: Int
)

enum class ToolCategory(val displayName: String) {
    CONVERTERS("Converters"),
    UTILITY("Utility"),
    CALCULATORS("Calculators"),
    PRODUCTIVITY("Productivity")
}

object ToolProvider {
    val allTools = listOf(
        // Converters
        Tool("unit_conv", "Unit Converter", "Weight and temperature", ToolCategory.CONVERTERS, R.drawable.ic_unit_converter),
        Tool("time_conv", "Time Converter", "Convert between time zones", ToolCategory.CONVERTERS, R.drawable.ic_history),
        Tool("currency_conv", "Currency Converter", "Real-time exchange rates", ToolCategory.CONVERTERS, R.drawable.ic_tools),
        
        // Utility
        Tool("qr_gen", "QR Generator", "Create QR codes for links or text", ToolCategory.UTILITY, R.drawable.ic_grid),
        Tool("stopwatch", "Stopwatch", "Precise timing with laps", ToolCategory.UTILITY, R.drawable.ic_history),
        Tool("password_gen", "Password Generator", "Secure and random passwords", ToolCategory.UTILITY, R.drawable.ic_settings),
        Tool("color_picker", "Color Picker", "Generate random hex colors", ToolCategory.UTILITY, R.drawable.ic_profile),
        
        // Productivity
        Tool("notes", "Notes", "Quick persistent scratchpad", ToolCategory.PRODUCTIVITY, R.drawable.ic_history),
        
        // Calculators
        Tool("percentage", "Percentage", "Quick value calculations", ToolCategory.CALCULATORS, R.drawable.ic_tools),
        Tool("discount", "Discount Calculator", "Sale price and savings", ToolCategory.CALCULATORS, R.drawable.ic_tools),
        Tool("tip_calc", "Tip Calculator", "Split bills and calculate tips", ToolCategory.CALCULATORS, R.drawable.ic_tools),
        Tool("bmi_calc", "BMI Calculator", "Check your body mass index", ToolCategory.CALCULATORS, R.drawable.ic_profile)
    )

    fun getToolsByCategory(category: ToolCategory): List<Tool> {
        return allTools.filter { it.category == category }
    }
    
    fun getMathTools() = allTools.filter { it.category == ToolCategory.CALCULATORS }
    fun getProductivityTools() = allTools.filter { it.category == ToolCategory.PRODUCTIVITY || it.category == ToolCategory.UTILITY }
}