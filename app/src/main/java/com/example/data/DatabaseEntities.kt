package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symbol: String,
    val name: String,
    val assetType: String, // "Mutual Fund", "Stock", "ETF"
    val amcName: String?,
    val type: String, // "BUY" or "SELL"
    val units: Double,
    val price: Double, // NAV or stock price at transaction
    val date: Long = System.currentTimeMillis(),
    val remarks: String = "",
    val portfolioId: String = "Default"
)

@Entity(tableName = "sip_plans")
data class SipPlan(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symbol: String,
    val name: String,
    val frequency: String, // "Weekly", "Monthly", "Quarterly"
    val amount: Double,
    val startDate: Long = System.currentTimeMillis(),
    val isActive: Boolean = true,
    val portfolioId: String = "Default"
)

@Entity(tableName = "dividend_announcements")
data class DividendAnnouncement(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symbol: String,
    val name: String,
    val ratePerUnit: Double,
    val announcementDate: Long,
    val exDividendDate: Long,
    val recordDate: Long
)

@Entity(tableName = "saved_documents")
data class SavedDocument(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val fundSymbol: String,
    val docName: String, // "Factsheet Q1", "FMR May", "Annual Report 2025"
    val docType: String, // "FMR", "Factsheet", "KIID", "Annual"
    val downloadUrl: String,
    val isDownloaded: Boolean = false,
    val localPath: String = ""
)

@Entity(tableName = "audit_logs")
data class AuditLog(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val action: String, // "LOGIN", "BUY", "SELL", "SYNC"
    val details: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "watchlist")
data class WatchlistItem(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symbol: String,
    val name: String,
    val assetType: String, // "Mutual Fund", "Stock", "ETF"
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "price_alerts")
data class PriceAlert(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val symbol: String,
    val name: String,
    val targetPrice: Double,
    val isAbove: Boolean,
    val isActive: Boolean = true,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "market_news")
data class MarketNews(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val category: String, // "Mutual Fund", "PSX", "SBP", "Economy"
    val snippet: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "user_settings")
data class UserSettings(
    @PrimaryKey val id: Int = 1,
    val userName: String = "Valued Investor",
    val email: String = "investor@pakistan.pk",
    val phone: String = "+92-300-1234567",
    val pinHash: String = "",
    val useBiometrics: Boolean = false,
    val notificationNavEnabled: Boolean = true,
    val notificationDividendEnabled: Boolean = true,
    val notificationMarketNewsEnabled: Boolean = true
)
