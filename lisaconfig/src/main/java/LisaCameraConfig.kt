package org.micam.lisa.config

/**
 * Device-specific camera configuration for Xiaomi 11 Lite 5G NE (`lisa`,
 * SM7325 / Snapdragon 778G). Everything hardware-specific lives here so
 * `camera-core` / `camera-ui` stay device-agnostic.
 *
 * Sensor inventory (community firmware references, `lisa` OS2.0.8.0):
 *  - wide:      Samsung GW3-class (`ofilm/semco_s5kgw3_wide`), 64 MP
 *  - ultrawide: Sony IMX355-class (`ofilm_imx355_ultra`), 8 MP, ~119°
 *  - macro:     Samsung (`ofilm/sunny_s5k5e9yx04_macro`), 5 MP telemacro
 *  - front:     Samsung (`sunny_s5k3t2_front`), 20 MP
 * ICP firmware: `vendor/firmware/CAMERA_ICP_170.elf`.
 *
 * Focal-length / focus values below are *classification hints* used to map
 * Camera2 logical/physical cameras to roles at runtime. They are widened
 * ranges, not datasheet claims; the runtime probe (`camera-core`) always
 * wins if it disagrees.
 */
object LisaCameraConfig {

    /** Lens roles used by the UI lens switcher. */
    enum class LensRole { WIDE, ULTRAWIDE, MACRO, FRONT, UNKNOWN }

    /**
     * Classify a camera from advertised characteristics.
     * @param focalLengthsMm `LENS_INFO_AVAILABLE_FOCAL_LENGTHS`
     * @param minFocusDistanceM `LENS_INFO_MINIMUM_FOCUS_DISTANCE` (diopters, 0 = fixed)
     * @param facingBack true for `LENS_FACING_BACK`
     * @param maxPixelCount megapixels of the largest JPEG stream (0 if unknown)
     */
    fun classify(
        focalLengthsMm: FloatArray,
        minFocusDistanceM: Float,
        facingBack: Boolean,
        maxPixelCount: Long,
    ): LensRole {
        if (!facingBack) return LensRole.FRONT
        val f = focalLengthsMm.minOrNull() ?: return LensRole.UNKNOWN
        // Macro modules focus very close: LENS_INFO_MINIMUM_FOCUS_DISTANCE
        // >= ~20 diopters (5 cm). Wide modules sit at ~10 (10 cm) on lisa —
        // an 8.0 threshold misclassified the main camera as MACRO.
        if (minFocusDistanceM >= 20f) return LensRole.MACRO
        return when {
            f <= 2.8f -> LensRole.ULTRAWIDE
            f >= 3.5f -> LensRole.WIDE
            // 2.8 < f < 3.5: disambiguate by resolution (macro is the 5 MP module).
            maxPixelCount in 1..6 -> LensRole.MACRO
            else -> LensRole.WIDE
        }
    }

    /** Expected hardware facts. `false` entries are documented limitations, not bugs. */
    object Expectation {
        /** QTI CamX HAL exposes a full-resolution (64 MP class) JPEG stream. */
        const val fullResMainStreamAdvertised = true
        /** No OIS actuator in the `lisa` main module inventory; probe stays authoritative. */
        const val oisHardwarePresent = false
        /** SuperEIS/SuperEISPro are CamX-private session modes (see re-camera-app). */
        const val superEisPubliclySelectable = false
        const val mainMp = 64
        const val ultrawideMp = 8
        const val macroMp = 5
        const val frontMp = 20
    }

    /** Recommended defaults when the HAL advertises a choice. */
    object Defaults {
        const val photoAspectLabel = "4:3"
        const val videoWidth = 1920
        const val videoHeight = 1080
        const val videoFps = 30
        const val slowMotionFps = 120
    }

    /**
     * AOSP device-tree integration reference (documentation string, not code
     * executed by this library). The community A17 port integration is:
     * `$(call inherit-product, vendor/xiaomi/miuicamera-lisa/device.mk)` in
     * `device/xiaomi/lisa/device.mk` (PixelOS `seventeen`). Our own app is a
     * normal installable; see camera-ui README for the priv-app variant.
     */
    const val DEVICE_MK_SNIPPET = """
        # camera-ui (micam-lisa) — installable app, no priv-app required.
        # Optional priv-app variant (ROM builds only): copy the built APK to
        # product/priv-app/MiCamLisa/ and grant the runtime permissions in
        # camera-ui/src/main/res/xml/privapp-permissions.xml.
    """
}
