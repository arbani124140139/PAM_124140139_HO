package com.itera.pam.p11.latihan

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.SessionLogger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

// TODO 1: delegasikan kontrak TimeSource ke `source`, override markNow() dihapus
class FakeClockProvider(val source: TestTimeSource = TestTimeSource()) :
    ClockProvider, TimeSource by source

class SessionLoggerTest {

    @Test
    fun endSessionMengembalikanDurasiYangDimajukanPadaFakeClock() {
        // TODO 2
        val fakeClock = FakeClockProvider()

        // TODO 3
        val logger = SessionLogger(fakeClock)
        logger.startSession()

        // TODO 4: majukan jam palsu 5 detik
        fakeClock.source += 5.seconds

        // TODO 5
        assertEquals(5.seconds, logger.endSession())
    }
}