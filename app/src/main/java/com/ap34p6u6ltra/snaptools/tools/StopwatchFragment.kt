package com.ap34p6u6ltra.snaptools.tools

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ap34p6u6ltra.snaptools.databinding.FragmentStopwatchBinding
import java.util.*

class StopwatchFragment : Fragment() {
    private var _binding: FragmentStopwatchBinding? = null
    private val binding get() = _binding!!

    private var seconds = 0
    private var running = false
    private val handler = Handler(Looper.getMainLooper())
    private val lapList = mutableListOf<String>()
    private lateinit var lapAdapter: LapAdapter

    private val runnable = object : Runnable {
        override fun run() {
            if (running) {
                seconds++
            }
            val hours = seconds / 3600
            val minutes = (seconds % 3600) / 60
            val secs = seconds % 60
            val time = String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, secs)
            binding.tvTimer.text = time
            handler.postDelayed(this, 1000)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentStopwatchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()

        binding.btnStartPause.setOnClickListener {
            if (running) {
                running = false
                binding.btnStartPause.text = "Start"
            } else {
                running = true
                binding.btnStartPause.text = "Pause"
            }
        }

        binding.btnReset.setOnClickListener {
            running = false
            seconds = 0
            binding.tvTimer.text = "00:00:00"
            binding.btnStartPause.text = "Start"
            lapList.clear()
            lapAdapter.notifyDataSetChanged()
        }

        binding.btnLap.setOnClickListener {
            if (running) {
                val lapTime = binding.tvTimer.text.toString()
                lapList.add(0, "Lap ${lapList.size + 1}: $lapTime")
                lapAdapter.notifyItemInserted(0)
                binding.rvLaps.scrollToPosition(0)
            }
        }

        handler.post(runnable)
    }

    private fun setupRecyclerView() {
        lapAdapter = LapAdapter(lapList)
        binding.rvLaps.layoutManager = LinearLayoutManager(context)
        binding.rvLaps.adapter = lapAdapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        handler.removeCallbacks(runnable)
        _binding = null
    }
}

class LapAdapter(private val laps: List<String>) : RecyclerView.Adapter<LapAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val text: TextView = view as TextView
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = TextView(parent.context).apply {
            textSize = 16f
            setPadding(32, 16, 32, 16)
            setTextColor(ContextCompat.getColor(context, com.ap34p6u6ltra.snaptools.R.color.text_primary))
        }
        return ViewHolder(view)
    }
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.text.text = laps[position]
    }
    override fun getItemCount(): Int = laps.size
}