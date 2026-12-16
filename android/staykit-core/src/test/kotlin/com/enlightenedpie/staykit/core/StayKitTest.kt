package com.enlightenedpie.staykit.core

import org.junit.Assert.assertEquals
import org.junit.Test

class StayKitTest {

    @Test
    fun `version is set`() {
        assertEquals("0.1.0", StayKit.VERSION)
    }
}