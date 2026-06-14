package com.example.a212577_aliya_nazatul_project2.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
import com.example.a212577_aliya_nazatul_project2.model.BmiRecord

@Dao
interface BmiDao {

    @Insert
    suspend fun insert(record: BmiRecord)

    @Query("SELECT * FROM bmi_records ORDER BY id DESC")
    fun getAllRecords(): Flow<List<BmiRecord>>
}