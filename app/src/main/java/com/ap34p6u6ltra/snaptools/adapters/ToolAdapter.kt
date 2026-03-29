package com.ap34p6u6ltra.snaptools.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ap34p6u6ltra.snaptools.data.Tool
import com.ap34p6u6ltra.snaptools.databinding.ItemToolGridBinding

class ToolAdapter(
    private var tools: List<Tool>,
    private val onItemClick: (Tool) -> Unit
) : RecyclerView.Adapter<ToolAdapter.ToolViewHolder>() {

    inner class ToolViewHolder(val binding: ItemToolGridBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ToolViewHolder {
        val binding = ItemToolGridBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ToolViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ToolViewHolder, position: Int) {
        val tool = tools[position]
        holder.binding.tvToolName.text = tool.name
        holder.binding.tvToolDesc.text = tool.description
        holder.binding.ivToolIcon.setImageResource(tool.icon)
        
        holder.itemView.setOnClickListener { onItemClick(tool) }
    }

    override fun getItemCount(): Int = tools.size

    fun updateTools(newTools: List<Tool>) {
        tools = newTools
        notifyDataSetChanged()
    }
}