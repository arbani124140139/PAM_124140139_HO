package com.itera.pam.p11.latihan

import com.itera.pam.p11.Counter
import kotlin.test.Test
import kotlin.test.assertEquals

class CounterTest {

    @Test
    fun increment_menambahSatu() {
        // Arrange
        val counter = Counter()
        // Act
        counter.increment()
        // Assert
        assertEquals(1, counter.value.value)
    }

    @Test
    fun decrement_tidakKurangDariNol() {
        val counter = Counter()
        counter.decrement()
        assertEquals(0, counter.value.value)
    }

    @Test
    fun reset_mengembalikanKeNol() {
        val counter = Counter()
        counter.increment()
        counter.increment()
        counter.reset()
        assertEquals(0, counter.value.value)
    }
}