package org.micam.lisa.config

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GcamTunedParamsTest {

    @Test
    fun matchesExtractedGcamConfigValues() {
        // Values extracted 2026-12-15 from BSG_fhd_v45.xml + Lisa_GW3_BSG96V45.xml.
        assertTrue(GcamTunedParams.videoStabilizationPreferred)
        assertFalse(GcamTunedParams.oisPreferred)
        assertEquals(1920, GcamTunedParams.defaultVideoWidth)
        assertEquals(1080, GcamTunedParams.defaultVideoHeight)
        assertEquals(30, GcamTunedParams.defaultVideoFps)
        assertEquals(15, GcamTunedParams.hdrBurstFramesBack)
        assertEquals(12, GcamTunedParams.hdrBurstFramesFront)
        assertEquals(1.0f, GcamTunedParams.saturationFixed, 0.001f)
        assertEquals(0.25f, GcamTunedParams.blackPoint, 0.001f)
        assertTrue(GcamTunedParams.rawCaptureAvailable)
        assertEquals(32772, GcamTunedParams.slowMoSessionId60)
        assertEquals(61448, GcamTunedParams.slowMoSessionId120)
        assertEquals(32888, GcamTunedParams.slowMoSessionId240)
    }

    @Test
    fun awbMeansWithinExtractedRanges() {
        // Two-config (BSG 9.6 + amixgraphy 9.1) averages; ranges span both tuners.
        assertTrue(GcamTunedParams.awbBgMeanA in 0.63f..0.73f)
        assertTrue(GcamTunedParams.awbBgMeanB in 0.66f..0.82f)
        assertTrue(GcamTunedParams.awbBgMeanC in 0.34f..0.40f)
        assertTrue(GcamTunedParams.awbBgMeanD in 0.44f..0.50f)
        assertEquals(61444, GcamTunedParams.sessionIdBaseVideo)
        assertEquals(61448, GcamTunedParams.sessionIdHdr10)
    }
}
