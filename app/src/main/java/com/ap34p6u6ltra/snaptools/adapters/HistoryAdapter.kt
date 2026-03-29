package com.ap34p6u6ltra.snaptools.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ap34p6u6ltra.snaptools.data.HistoryEntity
import com.ap34p6u6ltra.snaptools.databinding.ItemHistoryBinding
import java.text.SimpleDateFormat
import java.util.*

class HistoryAdapter(
    private var items: List<HistoryEntity>,
    private val onItemClick: (HistoryEntity) -> Unit
) : RecyclerView.Adapter<HistoryAdapter.HistoryViewHolder>() {

    inner class HistoryViewHolder(val binding: ItemHistoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryViewHolder {
        val binding = ItemHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return HistoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: HistoryViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvHistoryTitle.text = item.result
        
        val sdf = SimpleDateFormat("hh:mm a", Locale.getDefault())
        holder.binding.tvHistorySubtitle.text = "${item.toolName} • ${sdf.format(Date(item.timestamp))}"
        
        holder.itemView.setOnClickListener { onItemClick(item) }
    }

    override fun getItemCount(): Int = items.size

    fun updateData(newItems: List<HistoryEntity>) {
        items = newItems
        notifyDataSetChanged()
    }
}