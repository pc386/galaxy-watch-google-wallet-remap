package com.galaxywatch.googlewalletremap

import org.junit.Assert.assertEquals
import org.junit.Test

class ShortPressActionTest {
    @Test
    fun `stored recent apps value is restored`() {
        assertEquals(
            ShortPressAction.RECENT_APPS,
            ShortPressAction.fromStoredValue("RECENT_APPS"),
        )
    }

    @Test
    fun `missing or unknown value defaults to back`() {
        assertEquals(ShortPressAction.BACK, ShortPressAction.fromStoredValue(null))
        assertEquals(ShortPressAction.BACK, ShortPressAction.fromStoredValue("UNKNOWN"))
    }
}
