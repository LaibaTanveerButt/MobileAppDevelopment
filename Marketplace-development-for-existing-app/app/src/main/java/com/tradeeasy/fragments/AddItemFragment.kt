package com.tradeeasy.fragments

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.google.android.material.textfield.TextInputEditText
import com.tradeeasy.R
import com.tradeeasy.data.ItemEntity
import com.tradeeasy.repository.TradeEasyRepository
import com.tradeeasy.utils.SharedPrefsManager
import kotlinx.coroutines.launch

class AddItemFragment : Fragment() {

    private var selectedImageUri: Uri? = null
    private lateinit var ivSelectedImage: ImageView
    private lateinit var uploadPlaceholder: LinearLayout

    private val pickImageLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data
            selectedImageUri = data?.data
            if (selectedImageUri != null) {
                ivSelectedImage.setImageURI(selectedImageUri)
                ivSelectedImage.visibility = View.VISIBLE
                uploadPlaceholder.visibility = View.GONE
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? = inflater.inflate(R.layout.fragment_add_item, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        ivSelectedImage = view.findViewById(R.id.iv_selected_image)
        uploadPlaceholder = view.findViewById(R.id.upload_placeholder)

        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener {
            findNavController().popBackStack()
        }

        view.findViewById<FrameLayout>(R.id.btn_upload_photo).setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            pickImageLauncher.launch(intent)
        }

        view.findViewById<Button>(R.id.btn_post_job).setOnClickListener {
            findNavController().navigate(R.id.addJobFragment)
        }

        view.findViewById<Button>(R.id.btn_post_now).setOnClickListener {
            val title       = view.findViewById<TextInputEditText>(R.id.et_title).text.toString().trim()
            val category    = view.findViewById<TextInputEditText>(R.id.et_category).text.toString().trim()
            val description = view.findViewById<TextInputEditText>(R.id.et_description).text.toString().trim()

            if (title.isEmpty()) {
                Toast.makeText(requireContext(), "Please enter a title", Toast.LENGTH_SHORT).show()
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
                repo.addItem(ItemEntity(
                    title       = title,
                    category    = category,
                    description = description.ifEmpty { "No description provided" },
                    emoji       = "📦",
                    sellerName  = userName,
                    sellerId    = userId
                ))

                Toast.makeText(requireContext(), "✅ '$title' posted successfully!", Toast.LENGTH_LONG).show()
                findNavController().navigate(R.id.homeFragment)
            }
        }
    }
}
