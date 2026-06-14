package com.example.a212577_aliya_nazatul_project2.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bmi_records")
data class BmiRecord(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val bmi: Double,
    val category: String,
    val date: String,
    val weight: Float
)