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
import com.tradeeasy.R
import com.tradeeasy.repository.TradeEasyRepository
import kotlinx.coroutines.launch

class JobDetailFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_job_detail, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = TradeEasyRepository(requireContext())

        val tvEmoji = view.findViewById<TextView>(R.id.tv_job_detail_emoji)
        val tvTitle = view.findViewById<TextView>(R.id.tv_job_detail_title)
        val tvCompany = view.findViewById<TextView>(R.id.tv_job_company)
        val tvCategory = view.findViewById<TextView>(R.id.tv_job_detail_category)
        val tvSalary = view.findViewById<TextView>(R.id.tv_job_detail_salary)
        val tvDescription = view.findViewById<TextView>(R.id.tv_job_detail_description)
        val btnApply = view.findViewById<Button>(R.id.btn_add_to_listing)

        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            findNavController().popBackStack()
        }

        arguments?.let { bundle ->
            val jobId = bundle.getInt("jobId", -1)
            val jobTitle = bundle.getString("jobTitle", "Job Position")

            tvEmoji.text = bundle.getString("jobEmoji", "💼")
            tvTitle.text = jobTitle
            tvCompany.text = bundle.getString("jobCompany", "Company Agency")
            tvCategory.text = bundle.getString("jobCategory", "Employment")
            tvSalary.text = bundle.getString("jobSalary", "Competitive Rate")

            val desc = bundle.getString("jobDescription")
            tvDescription.text = if (!desc.isNullOrBlank()) desc else "We are looking for a qualified candidate to join our growing community team. Apply today!"

            btnApply.text = "Apply Now"
            btnApply.setOnClickListener {
                if (jobId != -1) {
                    lifecycleScope.launch {
                        repo.applyForJob(jobId)
                        Toast.makeText(requireContext(), "Success! You have applied for $jobTitle", Toast.LENGTH_LONG).show()
                        findNavController().popBackStack()
                    }
                }
            }
        }
    }
}
