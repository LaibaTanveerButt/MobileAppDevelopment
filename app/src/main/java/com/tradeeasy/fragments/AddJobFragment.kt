package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText
import com.tradeeasy.R
import com.tradeeasy.data.JobEntity
import com.tradeeasy.repository.TradeEasyRepository
import com.tradeeasy.utils.SharedPrefsManager
import kotlinx.coroutines.launch

class AddJobFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_add_job, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            findNavController().popBackStack()
        }

        view.findViewById<Button>(R.id.btn_post_item_tab).setOnClickListener {
            findNavController().navigate(R.id.addItemFragment)
        }

        view.findViewById<Button>(R.id.btn_post_now).setOnClickListener {
            val jobTitle = view.findViewById<TextInputEditText>(R.id.et_job_title).text.toString().trim()
            val category = view.findViewById<TextInputEditText>(R.id.et_category).text.toString().trim()
            val salary   = view.findViewById<TextInputEditText>(R.id.et_salary).text.toString().trim()

            if (jobTitle.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter a job title", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (category.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter a category", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val repo     = TradeEasyRepository(requireContext())
            val userId   = SharedPrefsManager.getUserId(requireContext())
            val userName = SharedPrefsManager.getUserName(requireContext())

            lifecycleScope.launch {
                repo.addJob(JobEntity(
                    title       = jobTitle,
                    company     = "@$userName",
                    category    = category,
                    salaryRate  = salary.ifEmpty { "Negotiable" },
                    description = "Posted by $userName",
                    emoji       = "💼",
                    posterId    = userId
                ))

                Toast.makeText(requireContext(), "✅ '$jobTitle' posted successfully!", Toast.LENGTH_LONG).show()
                findNavController().navigate(R.id.homeFragment)
            }
        }
    }
}
