package org.micam.lisa.config

/**
 * Tuned reference parameters mined from community GCam port configs for
 * `lisa` (BSG MGC 9.6: `BSG_fhd_v45.xml` SHA-256 7d48a69c…,
 * `Lisa_GW3_BSG96V45.xml` SHA-256 34c834a3…; celsoazevedo.com).
 *
 * These are **reference values**, not applied settings: the HAL owns AWB/
 * saturation/denoise, and micam-lisa keeps auto behaviour there. Values are
 * included where they document device capability (EIS on / OIS off), sane
 * defaults (1080p30), burst ceilings (15/12 frames) and vendor session IDs
 * (slow-mo needs CamX session modes — HAL-private, documented not used).
 * Full mapping: re-camera-app/docs/gcam-lisa-analysis.md.
 */
object GcamTunedParams {

    /** `pref_video_stabilization_key = 1` in both configs. */
    const val videoStabilizationPreferred = true

    /** `pref_video_stabilization_ois_key = 0`. Cross-validates on-device probe ([0] only). */
    const val oisPreferred = false

    /** `pref_video_resolution = RES_1080P`, `pref_video_fps_* = FPS_30`. */
    const val defaultVideoWidth = 1920
    const val defaultVideoHeight = 1080
    const val defaultVideoFps = 30

    /** `frame_count_b_photo_0 = 15`, `frame_count_f_photo_1 = 12` (HDR+ bursts). */
    const val hdrBurstFramesBack = 15
    const val hdrBurstFramesFront = 12

    /** `Saturation_* = 1.0` fixed, `fix_saturation = 1`; black point 0.25. */
    const val saturationFixed = 1.0f
    const val blackPoint = 0.25f

    /**
     * Google-AWB user-background model means extracted from 134 `gawb_*`
     * keys (reference only — HAL auto-AWB stays authoritative in our app).
     */
    const val awbBgMeanA = 0.678f
    const val awbBgMeanB = 0.759f
    const val awbBgMeanC = 0.389f
    const val awbBgMeanD = 0.470f

    /** GW3 config: `pref_camera_raw_output_option_available_key = 1`. */
    const val rawCaptureAvailable = true

    /**
     * CamX session IDs for high-speed video on the main camera from the GW3
     * config (`ses_60fps_id_key_0` etc.). Vendor session modes: readable
     * knowledge, NOT settable via public Camera2/CameraX — listed so the
     * HAL-private boundary is explicit.
     */
    const val slowMoSessionId60 = 32772
    const val slowMoSessionId120 = 61448
    const val slowMoSessionId240 = 32888
}
