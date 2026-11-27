package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.tradeeasy.R
import com.tradeeasy.adapters.AppliedJobsAdapter
import com.tradeeasy.models.Job
import com.tradeeasy.models.JobStatus
import com.tradeeasy.repository.TradeEasyRepository
import kotlinx.coroutines.launch

class AppliedJobsFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository
    private lateinit var recyclerView: RecyclerView
    private lateinit var tvEmpty: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_applied_jobs, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())
        recyclerView = view.findViewById(R.id.rv_applied_jobs)
        tvEmpty = view.findViewById(R.id.tv_empty_state)

        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            findNavController().popBackStack()
        }

        setupRecyclerView()
        loadAppliedJobs()

        view.findViewById<Button>(R.id.btn_saved).setOnClickListener {
            findNavController().navigate(R.id.savedItemsFragment)
        }
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
    }

    private fun loadAppliedJobs() {
        lifecycleScope.launch {
            val appliedEntities = repo.getAppliedJobs()
            if (appliedEntities.isEmpty()) {
                tvEmpty.visibility = View.VISIBLE
                recyclerView.visibility = View.GONE
            } else {
                tvEmpty.visibility = View.GONE
                recyclerView.visibility = View.VISIBLE

                val jobs = appliedEntities.map {
                    Job(
                        it.id, it.title, it.company, it.category, it.salaryRate, it.emoji, it.description,
                        isApplied = it.isApplied, isSaved = it.isSaved,
                        status = try {
                            JobStatus.valueOf(it.status)
                        } catch (e: Exception) {
                            JobStatus.ACTIVE
                        }
                    )
                }

                recyclerView.adapter = AppliedJobsAdapter(jobs) { job ->
                    Toast.makeText(
                        requireContext(),
                        "Job: ${job.title} — Status: ${job.status}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
