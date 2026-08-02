package com.example.tiptime

import org.junit.Assert.assertEquals
import org.junit.Test
import java.text.NumberFormat

class TipCalculatorTests {

    // 1. Skenario Standar: Pengujian tagihan normal
    @Test
    fun calculateTip_15Percent() {
        val amount = 10.00
        val expectedTip = NumberFormat.getCurrencyInstance().format(1.50)
        val actualTip = calculateTip(amount = amount)
        assertEquals(expectedTip, actualTip)
    }

    // 2. Skenario UJI KUSTOM (Sesuai Syarat Tugas): Tagihan Nol (0)
    @Test
    fun calculateTip_ZeroBillAmount() {
        val amount = 0.0
        val expectedTip = NumberFormat.getCurrencyInstance().format(0.0)
        val actualTip = calculateTip(amount = amount)
        assertEquals(expectedTip, actualTip)
    }
}