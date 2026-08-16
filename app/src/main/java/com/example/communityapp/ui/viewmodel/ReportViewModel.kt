package com.example.communityapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.communityapp.data.local.AppDatabase
import com.example.communityapp.data.model.Report
import com.example.communityapp.data.repository.ReportRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import java.util.UUID

class ReportViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ReportRepository
    val allReports: LiveData<List<Report>>

    init {
        val reportDao = AppDatabase.getInstance(application).reportDao()
        val firestore = FirebaseFirestore.getInstance()
        repository = ReportRepository(reportDao, firestore)
        allReports = repository.allReports.asLiveData()

        refreshData()
    }

    fun submitReport(title: String, category: String, description: String, location: String, urgency: String, imagePath: String? = null) {
        viewModelScope.launch {
            val newReport = Report(
                id = UUID.randomUUID().toString(),
                title = title,
                category = category,
                description = description,
                location = location,
                urgency = urgency,
                imagePath = imagePath
            )
            repository.createReport(newReport)
        }
    }

    fun refreshData() {
        viewModelScope.launch {
            repository.fetchRemoteReports()
        }
    }
}