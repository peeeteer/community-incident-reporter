package com.example.communityapp.data.repository

import com.example.communityapp.data.local.ReportDao
import com.example.communityapp.data.model.Report
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await

class ReportRepository(
    private val reportDao: ReportDao,
    private val firestore: FirebaseFirestore
) {
    val allReports: Flow<List<Report>> = reportDao.getAllReports()

    suspend fun createReport(report: Report) {
        reportDao.insertReport(report.copy(isSynced = false))

        try {
            firestore.collection("reports")
                .document(report.id)
                .set(report.copy(isSynced = true))
                .await()

            reportDao.insertReport(report.copy(isSynced = true))
        } catch (e: Exception) {
            // Unsynced state maintained in local database
        }
    }

    suspend fun fetchRemoteReports() {
        try {
            val snapshot = firestore.collection("reports").get().await()
            val remoteReports = snapshot.documents.mapNotNull { doc ->
                doc.toObject(Report::class.java)?.copy(isSynced = true)
            }
            reportDao.insertAll(remoteReports)
        } catch (e: Exception) {
            // Uses local Room data
        }
    }
}