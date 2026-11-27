package com.tradeeasy.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.tradeeasy.R
import com.tradeeasy.models.Job

class JobsAdapter(
    private val jobs: List<Job>,
    private val onJobClick: (Job) -> Unit
) : RecyclerView.Adapter<JobsAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        // Line 17 (The crash line): Ensure these match your item_job.xml file IDs exactly
        val tvTitle: TextView = view.findViewById(R.id.tv_job_title)
        val tvCompany: TextView = view.findViewById(R.id.tv_job_company)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        // Line 23: Double-check that it inflates R.layout.item_job
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_job, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val job = jobs[position]
        holder.tvTitle.text = job.title
        holder.tvCompany.text = job.company

        holder.itemView.setOnClickListener {
            onJobClick(job)
        }
    }

    override fun getItemCount(): Int = jobs.size
}