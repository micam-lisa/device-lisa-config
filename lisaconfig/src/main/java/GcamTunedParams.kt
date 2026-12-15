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
     * Google-AWB user-background model means: two-config averages of BSG 9.6
     * (134 `gawb_*` keys) and amixgraphy MGC 9.1 v15 (independent lisa tuner,
     * near-identical values — see re-camera-app/docs/gcam-lisa-analysis.md).
     * Reference only — HAL auto-AWB stays authoritative in our app.
     */
    const val awbBgMeanA = 0.682f
    const val awbBgMeanB = 0.764f
    const val awbBgMeanC = 0.365f
    const val awbBgMeanD = 0.459f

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

    /**
     * Amixgraphy MGC 9.1 v15 session table (main lens): base video/timelapse
     * session 61444 (24/30fps/autofps/timelapse), 60fps = 61448 (BSG GW3
     * lists 32772 instead — mod-dependent tables, both recorded), and an
     * HDR10 session 61448 (independent evidence HDR10 is vendor-session).
     */
    const val sessionIdBaseVideo = 61444
    const val sessionId60Amix = 61448
    const val sessionIdHdr10 = 61448
}
