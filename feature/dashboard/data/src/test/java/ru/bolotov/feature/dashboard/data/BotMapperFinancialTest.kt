package ru.bolotov.feature.dashboard.data

import org.junit.Assert.*
import org.junit.Test
import ru.bolotov.feature.dashboard.api.DtoBot

class BotMapperFinancialTest {
    @Test
    fun `executor subtotal and coverage remain distinct from the unknown total`() {
        val source = DtoBot.DashboardResponse(
            openPositions = emptyList(),
            closedTrades = emptyList(),
            metrics = DtoBot.DashboardMetrics(
                realizedPnl = null,
                dailyPnl = null,
                winRate = 50.0,
                closedTradesCount = 3,
                knownPnlTradesCount = 2,
                unknownPnlTradesCount = 1,
                knownRealizedPnl = 8.0
            )
        )
        val metrics = source.toDomain().metrics
        assertNull(metrics.realizedPnl)
        assertEquals(8.0, metrics.knownRealizedPnl)
        assertEquals(2, metrics.knownPnlTradesCount)
        assertEquals(1, metrics.unknownPnlTradesCount)
    }
}
