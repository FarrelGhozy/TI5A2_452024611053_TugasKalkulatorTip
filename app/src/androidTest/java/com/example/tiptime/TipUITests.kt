package com.example.tiptime

import com.example.tiptime.ui.theme.TipTimeTheme
import org.junit.Rule
import org.junit.Test
import java.text.NumberFormat

class TipUITests {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun calculate_15_percent_tip() {
        composeTestRule.setContent {
            TipTimeTheme {
                TipTimeLayout()
            }
        }

        // Menyimulasikan input angka 10
        composeTestRule.onNodeWithText("Jumlah Tagihan").performTextInput("10")

        // Memastikan teks hasil sesuai format mata uang perangkat
        val expectedTip = NumberFormat.getCurrencyInstance().format(1.5)
        composeTestRule.onNodeWithText("Jumlah Tip: $expectedTip").assertExists()
    }
}