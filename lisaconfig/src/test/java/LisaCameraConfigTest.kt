package org.micam.lisa.config

import org.junit.Assert.assertEquals
import org.junit.Test

class LisaCameraConfigTest {

    @Test
    fun wideWith10cmMinFocus_isWideNotMacro() {
        // lisa wide id0: focal 4.695mm, minFocus 10.0 diopters (on-device probe).
        assertEquals(
            LisaCameraConfig.LensRole.WIDE,
            LisaCameraConfig.classify(floatArrayOf(4.695f), 10f, true, 12),
        )
    }

    @Test
    fun telemacro33Diopters_isMacro() {
        // lisa macro id2: focal 4.1mm, minFocus 33.3 diopters.
        assertEquals(
            LisaCameraConfig.LensRole.MACRO,
            LisaCameraConfig.classify(floatArrayOf(4.1f), 33.3f, true, 5),
        )
    }

    @Test
    fun ultrawideShortFocal_isUltrawide() {
        assertEquals(
            LisaCameraConfig.LensRole.ULTRAWIDE,
            LisaCameraConfig.classify(floatArrayOf(1.65f), 5f, true, 8),
        )
    }

    @Test
    fun frontFacing_isFront() {
        assertEquals(
            LisaCameraConfig.LensRole.FRONT,
            LisaCameraConfig.classify(floatArrayOf(3.14f), 0f, false, 20),
        )
    }
}
