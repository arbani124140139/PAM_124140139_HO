package com.itera.pam.p11.latihan

import com.itera.pam.p11.ClockProvider
import com.itera.pam.p11.SessionLogger
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.time.Duration
import kotlin.time.Duration.Companion.seconds
import kotlin.time.TestTimeSource
import kotlin.time.TimeSource

class FakeClockProvider(
    private val testTimeSource: TestTimeSource = TestTimeSource()
) : ClockProvider, TimeSource by testTimeSource {

    // Majukan jam palsu secara manual
    fun advanceBy(duration: Duration) {
        testTimeSource += duration
    }
}

class SessionLoggerTest {

    @Test
    fun endSession_mengembalikanDurasiSesuaiJamPalsu() {
        val clock = FakeClockProvider()
        val logger = SessionLogger(clock)

        logger.startSession()
        clock.advanceBy(5.seconds)

        assertEquals(5.seconds, logger.endSession())
    }

    @Test
    fun endSession_tanpaStartSession_melemparError() {
        val logger = SessionLogger(FakeClockProvider())

        assertFailsWith<IllegalStateException> {
            logger.endSession()
        }
    }
}