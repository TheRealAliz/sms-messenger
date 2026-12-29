package com.tamadon.smsmessenger.core

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TextToolsTest {

    @Test
    fun `finds a code after a Persian keyword`() {
        assertEquals("482913", TextTools.otp("کد ورود شما: ۴۸۲۹۱۳"))
    }

    @Test
    fun `finds a code after an English keyword`() {
        assertEquals("7310", TextTools.otp("Your login code is 7310. Do not share it."))
    }

    @Test
    fun `keyword code wins over an earlier number`() {
        assertEquals("654321", TextTools.otp("سفارش 12345 آماده است. کد تحویل: 654321"))
    }

    @Test
    fun `does not guess a standalone number`() {
        assertNull(TextTools.otp("55221"))
        assertNull(TextTools.otp("سفارش 12345 آماده است"))
    }

    @Test
    fun `does not cut a code out of a longer number`() {
        assertNull(TextTools.otp("کد ورود شما: 123456789"))
        assertNull(TextTools.otp("Your code is 1234567890"))
    }

    @Test
    fun `ignores dates`() {
        assertNull(TextTools.otp("تاریخ 1405/08/12"))
        assertNull(TextTools.otp("2026-11-24"))
        assertNull(TextTools.otp("کد پیگیری 1405/08/12"))
    }

    @Test
    fun `ignores USSD and MMI tokens`() {
        assertNull(TextTools.otp("*1234*"))
        assertNull(TextTools.otp("#1234#"))
    }

    @Test
    fun `returns null when there is no number`() {
        assertNull(TextTools.otp("سلام، حال شما چطور است؟"))
    }

    @Test
    fun `extracts links and strips trailing punctuation`() {
        assertEquals(
            listOf("https://example.com/a?b=1"),
            TextTools.links("See https://example.com/a?b=1.")
        )
    }

    @Test
    fun `adds https to www links`() {
        assertEquals(listOf("https://www.example.org"), TextTools.links("www.example.org"))
    }

    @Test
    fun `strips Persian punctuation`() {
        assertEquals(listOf("https://example.com/x"), TextTools.links("لینک: https://example.com/x،"))
    }

    @Test
    fun `finds bare domains without www or scheme`() {
        assertEquals(listOf("https://digikala.ir"), TextTools.links("تخفیف امروز: digikala.ir"))
        assertEquals(
            listOf("https://shop.example.co.uk/p/1?a=2"),
            TextTools.links("shop.example.co.uk/p/1?a=2")
        )
    }

    @Test
    fun `does not treat file names or emails as links`() {
        assertEquals(emptyList<String>(), TextTools.links("photo.jpg and report.pdf"))
        assertEquals(emptyList<String>(), TextTools.links("contact user@example.com"))
    }

    @Test
    fun `does not treat ordinary words as links`() {
        assertEquals(emptyList<String>(), TextTools.links("version 1.2.3 is ready"))
    }

    @Test
    fun `deduplicates repeated links`() {
        assertEquals(
            listOf("https://example.com"),
            TextTools.links("https://example.com and https://example.com")
        )
    }
}
