package com.upcpocket.app.ui.nav

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DockBlurPolicyTest {

    @Test
    fun `visible dock records content when native blur is available and enabled`() {
        assertTrue(blur())
    }

    @Test
    fun `unsupported devices never record content`() {
        assertFalse(blur(nativeBlurAvailable = false))
    }

    @Test
    fun `disabled setting never records content`() {
        assertFalse(blur(userEnabled = false))
    }

    @Test
    fun `hidden docks never record content`() {
        assertFalse(blur(dockVisible = false))
    }

    private fun blur(
        dockVisible: Boolean = true,
        nativeBlurAvailable: Boolean = true,
        userEnabled: Boolean = true,
    ): Boolean = dockUsesNativeBlur(
        dockVisible = dockVisible,
        nativeBlurAvailable = nativeBlurAvailable,
        userEnabled = userEnabled,
    )
}
