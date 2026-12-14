package org.micam.lisa.config

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class VendorKeyProbeTest {

    @Test
    fun coversAllInventoryKeysPlusEisCaps() {
        // 59 com.xiaomi.* inventory keys + 7 xiaomi.capabilities.videoStabilization.* caps.
        assertEquals(66, VendorKeyProbe.all.size)
        assertEquals(7, VendorKeyProbe.eisKeys.size)
    }

    @Test
    fun eisKeysCarryVerifiedValues() {
        val preview = VendorKeyProbe.byKey("xiaomi.capabilities.videoStabilization.previewSupported")
        assertNotNull(preview)
        assertTrue(preview!!.expectedValue.contains("1"))
        val quality = VendorKeyProbe.byKey("xiaomi.capabilities.videoStabilization.quality")
        assertNotNull(quality)
        assertTrue(quality!!.expectedValue.contains("5, 30"))
        assertTrue(quality.prioritised)
    }

    @Test
    fun everyEntryHasProbeAndFallback() {
        VendorKeyProbe.all.forEach { info ->
            assertTrue("blank probe for ${info.key}", info.probeMethod.isNotBlank())
            assertTrue("blank fallback for ${info.key}", info.fallbackBehavior.isNotBlank())
            assertTrue("blank expected for ${info.key}", info.expectedValue.isNotBlank())
        }
    }

    @Test
    fun qcfaIsPrioritisedWithHonestFallback() {
        val qcfa = VendorKeyProbe.byKey("com.xiaomi.qcfa.supported")
        assertNotNull(qcfa)
        assertTrue(qcfa!!.prioritised)
        assertTrue(qcfa.fallbackBehavior.contains("max advertised"))
    }
}
