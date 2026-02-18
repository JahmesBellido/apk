package com.example.qrhistory.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ScanRecordDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(record: ScanRecord)

    @Query("SELECT * FROM scan_records ORDER BY scannedAtMillis DESC")
    fun observeAll(): Flow<List<ScanRecord>>
}
