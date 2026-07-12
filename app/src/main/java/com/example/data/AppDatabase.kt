package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        Transaction::class,
        WatchlistItem::class,
        PriceAlert::class,
        MarketNews::class,
        UserSettings::class,
        SipPlan::class,
        DividendAnnouncement::class,
        SavedDocument::class,
        AuditLog::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun watchlistDao(): WatchlistDao
    abstract fun priceAlertDao(): PriceAlertDao
    abstract fun newsDao(): NewsDao
    abstract fun settingsDao(): SettingsDao
    abstract fun sipPlanDao(): SipPlanDao
    abstract fun dividendAnnouncementDao(): DividendAnnouncementDao
    abstract fun savedDocumentDao(): SavedDocumentDao
    abstract fun auditLogDao(): AuditLogDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "pakistan_mutual_funds_db"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
