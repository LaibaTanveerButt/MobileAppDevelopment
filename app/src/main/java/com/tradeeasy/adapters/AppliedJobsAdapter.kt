package com.tradeeasy.adapters


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tradeeasy.R
import com.tradeeasy.models.Job

class AppliedJobsAdapter(
    private val jobs: List<Job>,
    private val onJobClick: (Job) -> Unit = {}
) : RecyclerView.Adapter<AppliedJobsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvEmoji: TextView = view.findViewById(R.id.tv_job_emoji)
        val tvTitle: TextView = view.findViewById(R.id.tv_job_title)
        val tvApplicant: TextView = view.findViewById(R.id.tv_applicant)
        val tvStatus: TextView = view.findViewById(R.id.tv_status)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_applied_job, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val job = jobs[position]
        holder.tvEmoji.text = job.emoji
        holder.tvTitle.text = job.title
        holder.tvApplicant.text = job.company
        holder.tvStatus.text = job.status.name.lowercase().replaceFirstChar { it.uppercase() }
        holder.itemView.setOnClickListener { onJobClick(job) }
    }

    override fun getItemCount() = jobs.size
}