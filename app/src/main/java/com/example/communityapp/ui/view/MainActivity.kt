package com.example.communityapp.ui.view

import android.Manifest
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.FileProvider
import androidx.recyclerview.widget.LinearLayoutManager
import coil.load
import com.example.communityapp.databinding.ActivityMainBinding
import com.example.communityapp.ui.viewmodel.ReportViewModel
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: ReportViewModel by viewModels()
    private val adapter = ReportAdapter()
    private var currentPhotoPath: String? = null

    private val takePictureLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success && currentPhotoPath != null) {
            binding.ivPreview.visibility = View.VISIBLE
            binding.ivPreview.load(File(currentPhotoPath!!))
        }
    }

    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            launchCamera()
        } else {
            Toast.makeText(this, "Camera permission denied", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.rvReports.layoutManager = LinearLayoutManager(this)
        binding.rvReports.adapter = adapter

        viewModel.allReports.observe(this) { reports ->
            adapter.submitList(reports)
        }

        binding.btnTakePhoto.setOnClickListener {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }

        binding.cgCategories.setOnCheckedChangeListener { group, checkedId ->
            if (checkedId == com.example.communityapp.R.id.chipOther) {
                binding.tilCategory.visibility = View.VISIBLE
            } else {
                binding.tilCategory.visibility = View.GONE
            }
        }

        binding.btnSubmit.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val category = getSelectedCategory()
            val urgency = getSelectedUrgency()
            val desc = binding.etDescription.text.toString().trim()
            val loc = binding.etLocation.text.toString().trim()

            if (title.isNotEmpty() && category.isNotEmpty()) {
                viewModel.submitReport(title, category, desc, loc, urgency, currentPhotoPath)
                clearForm()
                Toast.makeText(this, "Report Created!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please enter a title and select a category", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun getSelectedCategory(): String {
        return when (binding.cgCategories.checkedChipId) {
            com.example.communityapp.R.id.chipSafety -> "Safety"
            com.example.communityapp.R.id.chipPothole -> "Pothole"
            com.example.communityapp.R.id.chipTrash -> "Trash"
            com.example.communityapp.R.id.chipLighting -> "Lighting"
            com.example.communityapp.R.id.chipOther -> binding.etCategory.text.toString().trim()
            else -> ""
        }
    }

    private fun getSelectedUrgency(): String {
        return when (binding.cgUrgency.checkedChipId) {
            com.example.communityapp.R.id.chipLow -> "Low"
            com.example.communityapp.R.id.chipHigh -> "High"
            else -> "Medium"
        }
    }

    private fun launchCamera() {
        val photoFile: File? = try {
            createImageFile()
        } catch (ex: Exception) {
            null
        }

        photoFile?.also {
            val photoURI: Uri = FileProvider.getUriForFile(
                this,
                "${applicationContext.packageName}.fileprovider",
                it
            )
            takePictureLauncher.launch(photoURI)
        }
    }

    private fun createImageFile(): File {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir: File? = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile(
            "JPEG_${timeStamp}_",
            ".jpg",
            storageDir
        ).apply {
            currentPhotoPath = absolutePath
        }
    }

    private fun clearForm() {
        binding.etTitle.text?.clear()
        binding.etCategory.text?.clear()
        binding.cgCategories.clearCheck()
        binding.cgUrgency.check(com.example.communityapp.R.id.chipMedium)
        binding.etDescription.text?.clear()
        binding.etLocation.text?.clear()
        binding.ivPreview.visibility = View.GONE
        currentPhotoPath = null
    }
}