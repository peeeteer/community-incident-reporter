package com.example.communityapp.ui.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.communityapp.data.model.Report
import com.example.communityapp.databinding.ItemReportBinding
import java.io.File

class ReportAdapter : ListAdapter<Report, ReportAdapter.ReportViewHolder>(ReportDiffCallback()) {

    class ReportViewHolder(private val binding: ItemReportBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(report: Report) {
            binding.tvReportTitle.text = report.title
            binding.tvReportCategory.text = report.category
            binding.tvReportDescription.text = report.description
            binding.tvReportStatus.text = report.status.uppercase()
            binding.tvReportUrgency.text = "URGENCY: ${report.urgency.uppercase()}"

            // Heatmap based on Urgency
            val (bgColor, accentColor) = when (report.urgency.lowercase()) {
                "high" -> Pair(
                    com.example.communityapp.R.color.cat_safety,
                    com.example.communityapp.R.color.cat_safety_dark
                )
                "medium" -> Pair(
                    com.example.communityapp.R.color.cat_pothole,
                    com.example.communityapp.R.color.cat_pothole_dark
                )
                "low" -> Pair(
                    com.example.communityapp.R.color.cat_trash,
                    com.example.communityapp.R.color.cat_trash_dark
                )
                else -> Pair(
                    com.example.communityapp.R.color.cat_default,
                    com.example.communityapp.R.color.cat_default_dark
                )
            }

            binding.root.setCardBackgroundColor(androidx.core.content.ContextCompat.getColor(binding.root.context, bgColor))
            binding.tvReportUrgency.setTextColor(androidx.core.content.ContextCompat.getColor(binding.root.context, accentColor))
            binding.tvReportCategory.setTextColor(androidx.core.content.ContextCompat.getColor(binding.root.context, accentColor))
            
            // Icon based on Category
            val iconRes = when (report.category.lowercase()) {
                "safety" -> com.example.communityapp.R.drawable.ic_warning
                "pothole" -> com.example.communityapp.R.drawable.ic_construction
                "trash" -> com.example.communityapp.R.drawable.ic_delete
                "lighting" -> com.example.communityapp.R.drawable.ic_lightbulb
                else -> com.example.communityapp.R.drawable.ic_report
            }
            binding.ivReportIcon.setImageResource(iconRes)
            binding.ivReportIcon.setColorFilter(androidx.core.content.ContextCompat.getColor(binding.root.context, accentColor))

            if (report.imagePath != null) {
                binding.ivReportImage.visibility = android.view.View.VISIBLE
                binding.ivReportImage.load(File(report.imagePath))
            } else {
                binding.ivReportImage.visibility = android.view.View.GONE
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ReportViewHolder {
        val binding = ItemReportBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ReportViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ReportViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class ReportDiffCallback : DiffUtil.ItemCallback<Report>() {
        override fun areItemsTheSame(oldItem: Report, newItem: Report) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Report, newItem: Report) = oldItem == newItem
    }
}