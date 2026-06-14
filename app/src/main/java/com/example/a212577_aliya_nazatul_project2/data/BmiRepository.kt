package com.example.a212577_aliya_nazatul_project2.data

import com.example.a212577_aliya_nazatul_project2.model.BmiRecord

class BmiRepository(
    private val dao: BmiDao
) {

    val allRecords = dao.getAllRecords()

    suspend fun insert(record: BmiRecord) {
        dao.insert(record)
    }
}