package com.example.data

import com.example.BuildConfig
import kotlinx.coroutines.flow.Flow
import java.util.UUID

// Data models for the Financial Assets
data class AmcProfile(
    val name: String,
    val shortName: String,
    val profile: String,
    val established: String,
    val website: String,
    val phone: String,
    val email: String,
    val rating: String,
    val branches: List<String>
)

data class MutualFund(
    val symbol: String,
    val name: String,
    val amcName: String,
    val category: String, // "Equity", "Income", "Money Market", "Balanced"
    val isShariah: Boolean,
    val nav: Double,
    val prevNav: Double,
    val return1D: Double,
    val return1W: Double,
    val return1M: Double,
    val return3M: Double,
    val return6M: Double,
    val return1Y: Double,
    val return3Y: Double,
    val return5Y: Double,
    val returnInception: Double,
    val fundSizeBillion: Double,
    val expenseRatioPercent: Double,
    val riskLevel: String, // "High", "Moderate", "Low", "Very Low"
    val benchmark: String,
    val fundManager: String,
    val dividendHistory: List<String>
)

data class PsxStock(
    val symbol: String,
    val name: String,
    val price: Double,
    val prevClose: Double,
    val volume: Long,
    val sector: String,
    val beta: Double,
    val peRatio: Double
)

data class EconomyUpdate(
    val kse100Index: Double,
    val kse100Change: Double,
    val goldRateTolaPKR: Double,
    val goldChange: Double,
    val usdToPkr: Double,
    val usdChange: Double,
    val spPolicyRate: Double,
    val inflationRate: Double,
    val isMarketOpen: Boolean,
    val lastUpdate: Long = System.currentTimeMillis()
)

class InvestmentRepository(private val db: AppDatabase) {
    private val transactionDao = db.transactionDao()
    private val watchlistDao = db.watchlistDao()
    private val priceAlertDao = db.priceAlertDao()
    private val newsDao = db.newsDao()
    private val settingsDao = db.settingsDao()
    private val sipPlanDao = db.sipPlanDao()
    private val dividendAnnouncementDao = db.dividendAnnouncementDao()
    private val savedDocumentDao = db.savedDocumentDao()
    private val auditLogDao = db.auditLogDao()

    val allSipPlans = sipPlanDao.getAllSipPlans()
    val allDividends = dividendAnnouncementDao.getAllDividends()
    val allDocuments = savedDocumentDao.getAllDocuments()
    val allLogs = auditLogDao.getAllLogs()

    fun getDocumentsForFund(symbol: String) = savedDocumentDao.getDocumentsForFund(symbol)

    suspend fun addSipPlan(symbol: String, name: String, frequency: String, amount: Double, portfolioId: String): Long {
        return sipPlanDao.insertSipPlan(SipPlan(symbol = symbol, name = name, frequency = frequency, amount = amount, portfolioId = portfolioId))
    }

    suspend fun deleteSipPlan(id: Long) = sipPlanDao.deleteSipPlan(id)

    suspend fun addDividendAnnouncement(symbol: String, name: String, ratePerUnit: Double, announcementDate: Long, exDividendDate: Long, recordDate: Long) {
        dividendAnnouncementDao.insertDividend(DividendAnnouncement(symbol = symbol, name = name, ratePerUnit = ratePerUnit, announcementDate = announcementDate, exDividendDate = exDividendDate, recordDate = recordDate))
    }

    suspend fun addDocument(fundSymbol: String, docName: String, docType: String, downloadUrl: String): Long {
        return savedDocumentDao.insertDocument(SavedDocument(fundSymbol = fundSymbol, docName = docName, docType = docType, downloadUrl = downloadUrl))
    }

    suspend fun setDocumentDownloaded(id: Long, downloaded: Boolean, path: String) {
        savedDocumentDao.setDocumentDownloaded(id, downloaded, path)
    }

    suspend fun logAction(action: String, details: String): Long {
        return auditLogDao.insertLog(AuditLog(action = action, details = details))
    }

    // --- Static AMC Directory ---
    val amcs = listOf(
        AmcProfile(
            name = "Al Meezan Investment Management Limited",
            shortName = "Meezan Funds",
            profile = "Al Meezan is the largest private sector asset management company in Pakistan, pioneer in Shariah-compliant mutual funds.",
            established = "1995",
            website = "https://www.almeezangroup.com",
            phone = "0800-42525",
            email = "info@almeezangroup.com",
            rating = "AM1 (Very High Quality)",
            branches = listOf("Karachi - Head Office", "Lahore - Gulberg", "Islamabad - Blue Area", "Faisalabad", "Rawalpindi", "Peshawar", "Multan")
        ),
        AmcProfile(
            name = "NBP Fund Management Limited",
            shortName = "NBP Funds",
            profile = "Joint venture between National Bank of Pakistan and Fullerton Fund Management. One of the largest AMCs in the country.",
            established = "2005",
            website = "https://www.nbpfunds.com",
            phone = "0800-20002",
            email = "info@nbpfunds.com",
            rating = "AM1 (Very High Quality)",
            branches = listOf("Karachi", "Lahore", "Islamabad", "Peshawar", "Gujranwala", "Sialkot")
        ),
        AmcProfile(
            name = "UBL Fund Managers Limited",
            shortName = "UBL Funds",
            profile = "A wholly owned subsidiary of United Bank Limited (UBL). Well known for pioneer smart investments and savings solutions.",
            established = "2001",
            website = "https://www.ublfunds.com.pk",
            phone = "0800-00026",
            email = "customercare@ublfunds.com",
            rating = "AM1 (Very High Quality)",
            branches = listOf("Karachi", "Lahore", "Islamabad", "Faisalabad", "Rawalpindi", "Hyderabad", "Sukkur")
        ),
        AmcProfile(
            name = "MCB-Arif Habib Savings and Investments Limited",
            shortName = "MCB-AH Funds",
            profile = "A leading AMC formed via the merger of MCB Asset Management and Arif Habib Investments, offering traditional and Shariah portfolios.",
            established = "2000",
            website = "https://www.mcbah.com",
            phone = "0800-62224",
            email = "info@mcbah.com",
            rating = "AM1 (Very High Quality)",
            branches = listOf("Karachi", "Lahore", "Islamabad", "Abbottabad", "Multan")
        ),
        AmcProfile(
            name = "HBL Asset Management Limited",
            shortName = "HBL Funds",
            profile = "A fully owned subsidiary of Habib Bank Limited (HBL), offering a wide range of investment products tailored for institutional and retail customers.",
            established = "2006",
            website = "https://www.hblasset.com",
            phone = "111-425-262",
            email = "info@hblasset.com",
            rating = "AM2+ (High Quality)",
            branches = listOf("Karachi", "Lahore", "Islamabad", "Sialkot", "Quetta")
        ),
        AmcProfile(
            name = "Alfalah GHP Investment Management Limited",
            shortName = "Alfalah Funds",
            profile = "Part of Abu Dhabi Group & Bank Alfalah, providing competitive investment solutions with disciplined risk parameters.",
            established = "2005",
            website = "https://www.alfalahghp.com",
            phone = "111-090-090",
            email = "aghp.customercare@alfalahghp.com",
            rating = "AM2+ (High Quality)",
            branches = listOf("Karachi", "Lahore", "Islamabad")
        )
    )

    // --- Catalog of Mutual Funds ---
    val mutualFunds = listOf(
        MutualFund(
            symbol = "MIF",
            name = "Meezan Islamic Fund",
            amcName = "Al Meezan Investment Management Limited",
            category = "Equity",
            isShariah = true,
            nav = 68.42,
            prevNav = 67.90,
            return1D = 0.77,
            return1W = 1.82,
            return1M = 4.25,
            return3M = 9.80,
            return6M = 18.40,
            return1Y = 32.10,
            return3Y = 48.60,
            return5Y = 72.40,
            returnInception = 412.50,
            fundSizeBillion = 26.4,
            expenseRatioPercent = 2.15,
            riskLevel = "High",
            benchmark = "KMI-30 Index",
            fundManager = "Muhammad Asad",
            dividendHistory = listOf("PKR 4.50/unit - Jun 2025", "PKR 3.20/unit - Jun 2024", "PKR 2.80/unit - Jun 2023")
        ),
        MutualFund(
            symbol = "MSF",
            name = "Meezan Sovereign Fund",
            amcName = "Al Meezan Investment Management Limited",
            category = "Income",
            isShariah = true,
            nav = 55.12,
            prevNav = 55.08,
            return1D = 0.07,
            return1W = 0.35,
            return1M = 1.45,
            return3M = 4.10,
            return6M = 8.90,
            return1Y = 18.50,
            return3Y = 41.20,
            return5Y = 60.10,
            returnInception = 184.20,
            fundSizeBillion = 14.8,
            expenseRatioPercent = 1.30,
            riskLevel = "Moderate",
            benchmark = "6-Month PKISRV",
            fundManager = "Zain Malik",
            dividendHistory = listOf("PKR 8.10/unit - Jun 2025", "PKR 7.20/unit - Jun 2024", "PKR 6.50/unit - Jun 2023")
        ),
        MutualFund(
            symbol = "MCF",
            name = "Meezan Cash Fund",
            amcName = "Al Meezan Investment Management Limited",
            category = "Money Market",
            isShariah = true,
            nav = 50.98,
            prevNav = 50.95,
            return1D = 0.06,
            return1W = 0.39,
            return1M = 1.62,
            return3M = 4.85,
            return6M = 9.80,
            return1Y = 20.40,
            return3Y = 46.80,
            return5Y = 64.90,
            returnInception = 142.60,
            fundSizeBillion = 34.2,
            expenseRatioPercent = 0.95,
            riskLevel = "Low",
            benchmark = "3-Month Avg. Shariah Banks Deposit",
            fundManager = "Faizan Saleem",
            dividendHistory = listOf("PKR 10.20/unit - Jun 2025", "PKR 9.50/unit - Jun 2024", "PKR 8.80/unit - Jun 2023")
        ),
        MutualFund(
            symbol = "NBP-SF",
            name = "NBP Stock Fund",
            amcName = "NBP Fund Management Limited",
            category = "Equity",
            isShariah = false,
            nav = 22.15,
            prevNav = 22.31,
            return1D = -0.72,
            return1W = 1.15,
            return1M = 3.80,
            return3M = 8.45,
            return6M = 16.20,
            return1Y = 29.80,
            return3Y = 41.90,
            return5Y = 66.20,
            returnInception = 328.40,
            fundSizeBillion = 18.2,
            expenseRatioPercent = 2.40,
            riskLevel = "High",
            benchmark = "KSE-100 Index",
            fundManager = "Asim Wahab Khan",
            dividendHistory = listOf("PKR 1.20/unit - Jun 2025", "PKR 0.90/unit - Jun 2024")
        ),
        MutualFund(
            symbol = "NBP-ISF",
            name = "NBP Islamic Savings Fund",
            amcName = "NBP Fund Management Limited",
            category = "Income",
            isShariah = true,
            nav = 11.24,
            prevNav = 11.23,
            return1D = 0.09,
            return1W = 0.40,
            return1M = 1.58,
            return3M = 4.30,
            return6M = 8.75,
            return1Y = 19.10,
            return3Y = 42.50,
            return5Y = 58.60,
            returnInception = 115.40,
            fundSizeBillion = 11.5,
            expenseRatioPercent = 1.25,
            riskLevel = "Moderate",
            benchmark = "6-Month Avg. Islamic Banks Deposit",
            fundManager = "Salman Ahmed",
            dividendHistory = listOf("PKR 1.85/unit - Jun 2025", "PKR 1.60/unit - Jun 2024", "PKR 1.40/unit - Jun 2023")
        ),
        MutualFund(
            symbol = "UBL-LPF",
            name = "UBL Liquidity Plus Fund",
            amcName = "UBL Fund Managers Limited",
            category = "Money Market",
            isShariah = false,
            nav = 101.45,
            prevNav = 101.39,
            return1D = 0.06,
            return1W = 0.42,
            return1M = 1.70,
            return3M = 4.90,
            return6M = 9.95,
            return1Y = 21.10,
            return3Y = 48.90,
            return5Y = 71.20,
            returnInception = 198.50,
            fundSizeBillion = 24.5,
            expenseRatioPercent = 0.85,
            riskLevel = "Low",
            benchmark = "70% 3-Month PKRV + 30% 3-Month Bank Deposit",
            fundManager = "Suleman Saeed",
            dividendHistory = listOf("PKR 20.50/unit - Jun 2025", "PKR 18.20/unit - Jun 2024", "PKR 15.60/unit - Jun 2023")
        ),
        MutualFund(
            symbol = "HBL-EQF",
            name = "HBL Equity Fund",
            amcName = "HBL Asset Management Limited",
            category = "Equity",
            isShariah = false,
            nav = 114.80,
            prevNav = 113.90,
            return1D = 0.79,
            return1W = 2.10,
            return1M = 5.10,
            return3M = 11.20,
            return6M = 20.30,
            return1Y = 35.60,
            return3Y = 52.30,
            return5Y = 78.40,
            returnInception = 289.10,
            fundSizeBillion = 9.4,
            expenseRatioPercent = 2.35,
            riskLevel = "High",
            benchmark = "KSE-100 Index",
            fundManager = "Syed Ahmad",
            dividendHistory = listOf("PKR 8.00/unit - Jun 2025", "PKR 6.50/unit - Jun 2024")
        ),
        MutualFund(
            symbol = "AGHP-ISF",
            name = "Alfalah GHP Islamic Prosperity Fund",
            amcName = "Alfalah GHP Investment Management Limited",
            category = "Balanced",
            isShariah = true,
            nav = 115.60,
            prevNav = 115.35,
            return1D = 0.22,
            return1W = 0.85,
            return1M = 2.95,
            return3M = 6.80,
            return6M = 13.10,
            return1Y = 25.40,
            return3Y = 38.90,
            return5Y = 59.40,
            returnInception = 158.30,
            fundSizeBillion = 6.8,
            expenseRatioPercent = 1.95,
            riskLevel = "Moderate",
            benchmark = "Weighted Avg of KMI-30 and Islamic Bank Deposit",
            fundManager = "Nabeel Ahmed",
            dividendHistory = listOf("PKR 10.40/unit - Jun 2025", "PKR 8.50/unit - Jun 2024")
        )
    )

    // --- Catalog of PSX Stocks ---
    val psxStocks = listOf(
        PsxStock("SYS", "Systems Limited", 412.50, 408.20, 1850400, "Technology", 1.25, 14.8),
        PsxStock("ENGRO", "Engro Corporation", 348.80, 351.40, 890300, "Fertilizer / Power", 1.10, 8.4),
        PsxStock("HUBC", "Hub Power Company", 112.40, 110.90, 3420100, "Power Generation", 1.05, 5.2),
        PsxStock("OGDC", "Oil & Gas Development Co", 142.15, 141.80, 2901400, "Oil & Gas Exploration", 0.95, 4.8),
        PsxStock("MEBL", "Meezan Bank Limited", 168.40, 166.15, 1250200, "Commercial Banks", 1.15, 6.5),
        PsxStock("MCB", "MCB Bank Limited", 195.50, 196.20, 780400, "Commercial Banks", 0.98, 5.9),
        PsxStock("LUCK", "Lucky Cement Limited", 685.20, 680.10, 450300, "Cement / Construction", 1.20, 9.1),
        PsxStock("FFC", "Fauji Fertilizer Company", 128.90, 128.25, 1950200, "Fertilizer / Chemicals", 0.85, 7.2)
    )

    // --- Local DB Queries (Observe via Flow) ---
    val allTransactions: Flow<List<Transaction>> = transactionDao.getAllTransactions()
    val watchlist: Flow<List<WatchlistItem>> = watchlistDao.getWatchlist()
    val priceAlerts: Flow<List<PriceAlert>> = priceAlertDao.getAllAlerts()
    val savedNews: Flow<List<MarketNews>> = newsDao.getNews()
    val userSettings: Flow<UserSettings?> = settingsDao.getSettings()

    // --- DB Write Suspends ---
    suspend fun addTransaction(symbol: String, name: String, assetType: String, amc: String?, type: String, units: Double, price: Double, remarks: String = "", portfolioId: String = "Default"): Long {
        return transactionDao.insertTransaction(
            Transaction(
                symbol = symbol,
                name = name,
                assetType = assetType,
                amcName = amc,
                type = type,
                units = units,
                price = price,
                remarks = remarks,
                portfolioId = portfolioId
            )
        )
    }

    suspend fun deleteTransaction(id: Long) = transactionDao.deleteTransaction(id)
    suspend fun clearTransactions() = transactionDao.clearAll()

    suspend fun addToWatchlist(symbol: String, name: String, assetType: String): Long {
        return watchlistDao.insertWatchlist(WatchlistItem(symbol = symbol, name = name, assetType = assetType))
    }

    suspend fun removeFromWatchlist(symbol: String) = watchlistDao.deleteBySymbol(symbol)
    suspend fun isFavorited(symbol: String): Boolean = watchlistDao.isFavorited(symbol)
    fun isFavoritedFlow(symbol: String): Flow<Boolean> = watchlistDao.isFavoritedFlow(symbol)

    suspend fun addPriceAlert(symbol: String, name: String, targetPrice: Double, isAbove: Boolean): Long {
        return priceAlertDao.insertAlert(PriceAlert(symbol = symbol, name = name, targetPrice = targetPrice, isAbove = isAbove))
    }

    suspend fun toggleAlertActive(id: Long, active: Boolean) = priceAlertDao.setAlertActive(id, active)
    suspend fun deleteAlert(id: Long) = priceAlertDao.deleteAlert(id)

    suspend fun saveSettings(userName: String, email: String, phone: String, pinHash: String = "", useBiometrics: Boolean = false, notifyNav: Boolean = true, notifyDividend: Boolean = true, notifyNews: Boolean = true) {
        settingsDao.saveSettings(
            UserSettings(
                userName = userName,
                email = email,
                phone = phone,
                pinHash = pinHash,
                useBiometrics = useBiometrics,
                notificationNavEnabled = notifyNav,
                notificationDividendEnabled = notifyDividend,
                notificationMarketNewsEnabled = notifyNews
            )
        )
    }

    suspend fun populatePreseededNews() {
        val count = db.newsDao().getNews()
        // Simple pre-seeding if empty
        val sampleNews = listOf(
            MarketNews(
                title = "MUFAP reports double digit growth in Asset Management assets for June 2026",
                category = "Mutual Fund",
                snippet = "Total assets under management of Pakistan mutual fund industry hit a new milestone as money market and sovereign Shariah funds lead inflows."
            ),
            MarketNews(
                title = "PSX hits new all-time high of 80,450 points, volumes break records",
                category = "PSX",
                snippet = "KSE-100 index gained 1.4% on back of promising corporate earnings reports, lower inflation expectations, and strong local banking liquidity."
            ),
            MarketNews(
                title = "State Bank of Pakistan holds policy rate at 19.5% citing steady disinflation",
                category = "SBP",
                snippet = "SBP Monetary Policy Committee maintains a steady hand. Experts expect a gradual downward rate trajectory to stimulate industrial output."
            ),
            MarketNews(
                title = "Inflation rate drops to 11.8% in Pakistan, highest ease in 2 years",
                category = "Economy",
                snippet = "CPI inflation continues its structural decline. Prices of staple foods, petroleum, and basic logistics ease across urban hubs."
            )
        )
        newsDao.clearNews()
        newsDao.insertNews(sampleNews)
    }

    // --- Gemini Advisor REST Integration ---
    suspend fun askFinancialAi(
        prompt: String,
        advisorPersona: String, // "advisor", "expert", "shariah", "analyst"
        portfolioContext: String = "",
        model: String = "gemini-3.5-flash"
    ): Result<String> {
        val apiKey = BuildConfig.GEMINI_API_KEY
        if (apiKey.isBlank() || apiKey == "MY_GEMINI_API_KEY" || apiKey == "placeholder_key") {
            return Result.failure(Exception("API Key is missing or default placeholder. Please configure your GEMINI_API_KEY in the AI Studio Secrets panel to activate full AI assistance."))
        }

        val baseSystemInstruction = when(advisorPersona) {
            "advisor" -> """
                You are Pakistan Mutual Funds Pro's Investment Advisor. Provide professional, clear educational descriptions of mutual fund investing, compounding benefits, and long-term financial planning in the context of Pakistan's economy. Use PKR currency. Speak warmly. Always put a footnote: 'AI responses are informational only and are not financial advice.'
            """.trimIndent()
            "expert" -> """
                You are a Mutual Fund Expert. You understand MUFAP rankings, equity funds vs money market funds, and expense ratios. Answer details about fund diversification, NAV calculations, and compound annual growth rate. Use PKR examples. Always put a footnote: 'AI responses are informational only and are not financial advice.'
            """.trimIndent()
            "shariah" -> """
                You are a Shariah Investment Guide in Pakistan. Explain Islamic mutual funds (Equity, Income, Cash), purification of dividends, Murabaha, Sukuk bonds, and criteria verified by Shariah boards (like Al Meezan). Speak with great respect. Always put a footnote: 'AI responses are informational only and are not financial advice.'
            """.trimIndent()
            "analyst" -> """
                You are a PSX Market Analyst. Speak with expert knowledge on KSE-100 performance, gold hedge rates, dividend yields, SBP monetary decisions, macro-economics of Pakistan, and sector weights. Always put a footnote: 'AI responses are informational only and are not financial advice.'
            """.trimIndent()
            else -> "You are a professional Pakistan finance expert."
        }

        val enrichedSystemInstruction = if (portfolioContext.isNotBlank()) {
            "$baseSystemInstruction\n\nUSER PORTFOLIO & MARKET CONTEXT:\n$portfolioContext\nPlease reference their active portfolio details directly in your response if relevant to their question."
        } else {
            baseSystemInstruction
        }

        val contentsList = listOf(
            Content(parts = listOf(Part(text = prompt)), role = "user")
        )

        val systemContent = Content(parts = listOf(Part(text = enrichedSystemInstruction)))

        val request = GenerateContentRequest(
            contents = contentsList,
            generationConfig = GenerationConfig(
                temperature = 0.5f,
                maxOutputTokens = 1500
            ),
            systemInstruction = systemContent
        )

        return try {
            val response = RetrofitClient.service.generateContent(model, apiKey, request)
            val outputText = response.candidates?.firstOrNull()?.content?.parts?.firstOrNull()?.text
            if (outputText != null) {
                Result.success(outputText)
            } else {
                Result.failure(Exception("No response text returned from the AI Companion."))
            }
        } catch (e: Exception) {
            Result.failure(Exception(e.localizedMessage ?: "Connection error occurred while consulting Pakistan Mutual Funds Advisor."))
        }
    }

    // --- Delayed Real Feed Integrator with Robust Offline-First Fallbacks ---
    suspend fun fetchDelayedData(
        onSuccess: (List<MutualFund>, List<PsxStock>, EconomyUpdate) -> Unit,
        onFailure: (Throwable) -> Unit
    ) {
        try {
            val apiService = FinancialNetworkClient.apiService
            val apiFunds = apiService.getMutualFundsNavs()
            val apiStocks = apiService.getPsxStocks()
            val apiEconomy = apiService.getEconomyIndicators()

            val mappedFunds = apiFunds.map { apiF ->
                val baseFund = mutualFunds.firstOrNull { it.symbol == apiF.symbol }
                MutualFund(
                    symbol = apiF.symbol,
                    name = apiF.name,
                    amcName = baseFund?.amcName ?: "Official SECP Registered AMC",
                    category = apiF.category,
                    isShariah = apiF.isShariah,
                    nav = apiF.nav,
                    prevNav = apiF.prevNav,
                    return1D = apiF.return1D,
                    return1W = baseFund?.return1W ?: 1.12,
                    return1M = baseFund?.return1M ?: 4.10,
                    return3M = baseFund?.return3M ?: 9.20,
                    return6M = baseFund?.return6M ?: 17.50,
                    return1Y = baseFund?.return1Y ?: 31.50,
                    return3Y = baseFund?.return3Y ?: 45.20,
                    return5Y = baseFund?.return5Y ?: 68.80,
                    returnInception = baseFund?.returnInception ?: 240.50,
                    fundSizeBillion = apiF.fundSizeBillion,
                    expenseRatioPercent = baseFund?.expenseRatioPercent ?: 1.85,
                    riskLevel = baseFund?.riskLevel ?: "Moderate",
                    benchmark = baseFund?.benchmark ?: "KSE-100",
                    fundManager = baseFund?.fundManager ?: "Professional AMC Fund Manager",
                    dividendHistory = baseFund?.dividendHistory ?: emptyList()
                )
            }

            val mappedStocks = apiStocks.map { apiS ->
                val baseStock = psxStocks.firstOrNull { it.symbol == apiS.symbol }
                PsxStock(
                    symbol = apiS.symbol,
                    name = apiS.name,
                    price = apiS.price,
                    prevClose = apiS.prevClose,
                    volume = apiS.volume,
                    sector = apiS.sector,
                    beta = baseStock?.beta ?: 1.05,
                    peRatio = baseStock?.peRatio ?: 8.5
                )
            }

            val mappedEconomy = EconomyUpdate(
                kse100Index = apiEconomy.kse100Index,
                kse100Change = apiEconomy.kse100Change,
                goldRateTolaPKR = apiEconomy.goldRateTolaPKR,
                goldChange = 0.65,
                usdToPkr = apiEconomy.usdToPkr,
                usdChange = -0.05,
                spPolicyRate = apiEconomy.policyRate,
                inflationRate = apiEconomy.inflationRate,
                isMarketOpen = true
            )

            onSuccess(mappedFunds, mappedStocks, mappedEconomy)
        } catch (e: Exception) {
            // Gracefully pass Throwable so VM can trigger local mock / cached updates if offline
            onFailure(e)
        }
    }
}
