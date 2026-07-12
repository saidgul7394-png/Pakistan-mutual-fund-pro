package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE symbol = :symbol ORDER BY date DESC")
    fun getTransactionsBySymbol(symbol: String): Flow<List<Transaction>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: Transaction): Long

    @Query("DELETE FROM transactions WHERE id = :id")
    suspend fun deleteTransaction(id: Long)

    @Query("DELETE FROM transactions")
    suspend fun clearAll()
}

@Dao
interface WatchlistDao {
    @Query("SELECT * FROM watchlist ORDER BY timestamp DESC")
    fun getWatchlist(): Flow<List<WatchlistItem>>

    @Query("SELECT EXISTS(SELECT 1 FROM watchlist WHERE symbol = :symbol LIMIT 1)")
    fun isFavoritedFlow(symbol: String): Flow<Boolean>

    @Query("SELECT EXISTS(SELECT 1 FROM watchlist WHERE symbol = :symbol LIMIT 1)")
    suspend fun isFavorited(symbol: String): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWatchlist(item: WatchlistItem): Long

    @Query("DELETE FROM watchlist WHERE symbol = :symbol")
    suspend fun deleteBySymbol(symbol: String)
}

@Dao
interface PriceAlertDao {
    @Query("SELECT * FROM price_alerts ORDER BY timestamp DESC")
    fun getAllAlerts(): Flow<List<PriceAlert>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: PriceAlert): Long

    @Query("UPDATE price_alerts SET isActive = :active WHERE id = :id")
    suspend fun setAlertActive(id: Long, active: Boolean)

    @Query("DELETE FROM price_alerts WHERE id = :id")
    suspend fun deleteAlert(id: Long)
}

@Dao
interface NewsDao {
    @Query("SELECT * FROM market_news ORDER BY timestamp DESC")
    fun getNews(): Flow<List<MarketNews>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNews(news: List<MarketNews>)

    @Query("DELETE FROM market_news")
    suspend fun clearNews()
}

@Dao
interface SettingsDao {
    @Query("SELECT * FROM user_settings WHERE id = 1 LIMIT 1")
    fun getSettings(): Flow<UserSettings?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveSettings(settings: UserSettings)
}

@Dao
interface SipPlanDao {
    @Query("SELECT * FROM sip_plans ORDER BY startDate DESC")
    fun getAllSipPlans(): Flow<List<SipPlan>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSipPlan(plan: SipPlan): Long

    @Query("DELETE FROM sip_plans WHERE id = :id")
    suspend fun deleteSipPlan(id: Long)
}

@Dao
interface DividendAnnouncementDao {
    @Query("SELECT * FROM dividend_announcements ORDER BY exDividendDate DESC")
    fun getAllDividends(): Flow<List<DividendAnnouncement>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDividend(announcement: DividendAnnouncement): Long

    @Query("DELETE FROM dividend_announcements")
    suspend fun clearAll()
}

@Dao
interface SavedDocumentDao {
    @Query("SELECT * FROM saved_documents ORDER BY id DESC")
    fun getAllDocuments(): Flow<List<SavedDocument>>

    @Query("SELECT * FROM saved_documents WHERE fundSymbol = :symbol")
    fun getDocumentsForFund(symbol: String): Flow<List<SavedDocument>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDocument(doc: SavedDocument): Long

    @Query("UPDATE saved_documents SET isDownloaded = :downloaded, localPath = :path WHERE id = :id")
    suspend fun setDocumentDownloaded(id: Long, downloaded: Boolean, path: String)
}

@Dao
interface AuditLogDao {
    @Query("SELECT * FROM audit_logs ORDER BY timestamp DESC")
    fun getAllLogs(): Flow<List<AuditLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLog(log: AuditLog): Long
}
