package com.tradeeasy.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.tabs.TabLayout
import com.tradeeasy.R
import com.tradeeasy.TradeEasyApp
import com.tradeeasy.adapters.FeaturedItemsAdapter
import com.tradeeasy.adapters.JobsAdapter
import com.tradeeasy.models.Job
import com.tradeeasy.models.MarketplaceItem
import com.tradeeasy.repository.TradeEasyRepository
import com.tradeeasy.utils.SharedPrefsManager
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HomeFragment : Fragment() {

    private lateinit var repo: TradeEasyRepository
    private lateinit var rvItems: RecyclerView
    private lateinit var rvJobs: RecyclerView
    private lateinit var etSearch: EditText
    private lateinit var tvGreeting: TextView
    private lateinit var sectionItems: View
    private lateinit var loadingProgress: ProgressBar
    private lateinit var scrollContent: View
    private lateinit var tabLayout: TabLayout

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_home, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        repo = (requireActivity().application as TradeEasyApp).repository
        
        // Initialize basic views
        tvGreeting = view.findViewById(R.id.tv_greeting)
        loadingProgress = view.findViewById(R.id.loading_progress)
        scrollContent = view.findViewById(R.id.scroll_content)
        tabLayout = view.findViewById(R.id.tab_layout)
        rvItems = view.findViewById(R.id.rv_featured_items)
        rvJobs = view.findViewById(R.id.rv_recent_jobs)
        etSearch = view.findViewById(R.id.et_search)
        sectionItems = view.findViewById(R.id.section_items)

        // Set greeting immediately (cached in SharedPrefs)
        val userName = SharedPrefsManager.getUserName(requireContext())
        tvGreeting.text = "Hello, ${userName.split(" ")[0]}!"

        // CRITICAL: Delay heavy UI setup until after the fragment has fully settled
        view.post {
            if (isAdded) {
                setupRecyclerViews()
                setupTabs()
                loadAllData()
            }
        }

        etSearch.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                performSearch(etSearch.text.toString())
                true
            } else false
        }

        view.findViewById<View>(R.id.iv_notifications).setOnClickListener {
            showNotificationsDialog()
        }
    }

    private fun setupTabs() {
        if (tabLayout.tabCount == 0) {
            tabLayout.addTab(tabLayout.newTab().setText("Items"))
            tabLayout.addTab(tabLayout.newTab().setText("Jobs"))
        }

        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                if (tab?.position == 1) {
                    sectionItems.visibility = View.GONE
                    loadJobsOnly()
                } else {
                    sectionItems.visibility = View.VISIBLE
                    loadAllData()
                }
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    private fun setupRecyclerViews() {
        rvItems.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        rvJobs.layoutManager = LinearLayoutManager(requireContext())
        rvJobs.isNestedScrollingEnabled = false
    }

    private fun loadAllData() {
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val (items, jobs) = withContext(Dispatchers.Default) {
                    val itemEntities = repo.getAllItems()
                    val jobEntities = repo.getAllJobs()
                    
                    val mappedItems = itemEntities.map {
                        MarketplaceItem(it.id, it.title, it.category, it.description, it.emoji, it.sellerName)
                    }
                    val mappedJobs = jobEntities.map {
                        Job(it.id, it.title, it.company, it.category, it.salaryRate, it.emoji, it.description)
                    }
                    Pair(mappedItems, mappedJobs)
                }

                rvItems.adapter = FeaturedItemsAdapter(items) { item -> navigateToItemDetail(item) }
                rvJobs.adapter = JobsAdapter(jobs) { job -> navigateToJobDetail(job) }
                
                loadingProgress.visibility = View.GONE
                scrollContent.visibility = View.VISIBLE

            } catch (e: Exception) {
                loadingProgress.visibility = View.GONE
                scrollContent.visibility = View.VISIBLE
            }
        }
    }

    private fun loadJobsOnly() {
        viewLifecycleOwner.lifecycleScope.launch {
            val jobs = withContext(Dispatchers.Default) {
                repo.getAllJobs().map {
                    Job(it.id, it.title, it.company, it.category, it.salaryRate, it.emoji, it.description)
                }
            }
            rvJobs.adapter = JobsAdapter(jobs) { job -> navigateToJobDetail(job) }
        }
    }

    private fun performSearch(query: String) {
        if (query.isEmpty()) {
            loadAllData()
            return
        }
        viewLifecycleOwner.lifecycleScope.launch {
            val (filteredItems, filteredJobs) = withContext(Dispatchers.Default) {
                val items = repo.searchItems(query).map {
                    MarketplaceItem(it.id, it.title, it.category, it.description, it.emoji, it.sellerName)
                }
                val jobs = repo.searchJobs(query).map {
                    Job(it.id, it.title, it.company, it.category, it.salaryRate, it.emoji, it.description)
                }
                Pair(items, jobs)
            }
            rvItems.adapter = FeaturedItemsAdapter(filteredItems) { item -> navigateToItemDetail(item) }
            rvJobs.adapter = JobsAdapter(filteredJobs) { job -> navigateToJobDetail(job) }
        }
    }

    private fun showNotificationsDialog() {
        val notifications = arrayOf("New message from Sarah J.", "Your listing has 5 views", "New job posted", "Welcome!")
        AlertDialog.Builder(requireContext())
            .setTitle("Notifications")
            .setItems(notifications) { _, which ->
                Toast.makeText(requireContext(), "Opening: ${notifications[which]}", Toast.LENGTH_SHORT).show()
            }
            .setPositiveButton("Clear All", null)
            .show()
    }

    private fun navigateToItemDetail(item: MarketplaceItem) {
        val args = Bundle().apply {
            putInt("itemId", item.id)
            putString("itemTitle", item.name)
            putString("itemCategory", item.category)
            putString("itemDescription", item.description)
            putString("itemEmoji", item.emoji)
            putString("itemSeller", item.seller)
        }
        findNavController().navigate(R.id.action_home_to_itemDetail, args)
    }

    private fun navigateToJobDetail(job: Job) {
        val args = Bundle().apply {
            putInt("jobId", job.id)
            putString("jobTitle", job.title)
            putString("jobCompany", job.company)
            putString("jobCategory", job.category)
            putString("jobSalary", job.salaryRate)
            putString("jobEmoji", job.emoji)
            putString("jobDescription", job.description)
        }
        findNavController().navigate(R.id.action_home_to_jobDetail, args)
    }
}
