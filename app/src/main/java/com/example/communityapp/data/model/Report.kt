package com.example.communityapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
@Entity(tableName = "reports")
data class Report(
    @PrimaryKey
    @field:Json(name = "id")
    val id: String = "",

    @field:Json(name = "title")
    val title: String = "",

    @field:Json(name = "category")
    val category: String = "",

    @field:Json(name = "description")
    val description: String = "",

    @field:Json(name = "location")
    val location: String = "",

    @field:Json(name = "imagePath")
    val imagePath: String? = null,

    @field:Json(name = "status")
    val status: String = "Pending",

    @field:Json(name = "urgency")
    val urgency: String = "Medium",

    @field:Json(name = "timestamp")
    val timestamp: Long = System.currentTimeMillis(),

    @field:Json(name = "isSynced")
    val isSynced: Boolean = false
)