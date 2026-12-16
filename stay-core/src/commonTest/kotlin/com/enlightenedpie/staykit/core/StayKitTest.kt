package com.enlightenedpie.staykit.core

import kotlin.test.Test
import kotlin.test.assertEquals

class StayKitTest {
    @Test
    fun versionIsDefined() {
        assertEquals("0.1.0", StayKit.VERSION)
    }
}
