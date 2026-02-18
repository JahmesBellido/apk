package com.example.qrhistory.data

import kotlinx.coroutines.flow.Flow

class ScanRepository(private val dao: ScanRecordDao) {
    fun history(): Flow<List<ScanRecord>> = dao.observeAll()

    suspend fun save(qrText: String, scannedAtMillis: Long) {
        dao.insert(ScanRecord(qrText = qrText, scannedAtMillis = scannedAtMillis))
    }
}
