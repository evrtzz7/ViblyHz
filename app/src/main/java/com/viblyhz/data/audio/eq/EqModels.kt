package com.viblyhz.data.audio.eq

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.data.audio.eq.EqFilterType")
enum class EqFilterType(
    val apoCode: String,
) {
    PEAK("PK"),
    LOW_SHELF("LSC"),
    HIGH_SHELF("HSC"),
    LOW_PASS("LPQ"),
    HIGH_PASS("HPQ"),
    ;

    val hasGain: Boolean
        get() = this == PEAK || this == LOW_SHELF || this == HIGH_SHELF
}

@Serializable @SerialName("io.github.aedev.flow.data.audio.eq.EqBand")
data class EqBand(
    val frequency: Double,
    val gain: Double = 0.0,
    val q: Double = EqLimits.DEFAULT_PEAK_Q,
    val type: EqFilterType = EqFilterType.PEAK,
    val enabled: Boolean = true,
)

@Serializable @SerialName("io.github.aedev.flow.data.audio.eq.EqCurve")
data class EqCurve(
    val preamp: Double = 0.0,
    val bands: List<EqBand> = emptyList(),
)

@Serializable @SerialName("io.github.aedev.flow.data.audio.eq.EqMode")
enum class EqMode {
    PARAMETRIC,
    GRAPHIC,
}

@Serializable @SerialName("io.github.aedev.flow.data.audio.eq.EqPreset")
data class EqPreset(
    val id: String,
    val name: String,
    val curve: EqCurve,
    val mode: EqMode = EqMode.PARAMETRIC,
    val imported: Boolean = false,
)

/** How strongly stereo is widened. Stored by name. */
@Serializable @SerialName("io.github.aedev.flow.data.audio.eq.EqSpatialSound")
enum class EqSpatialSound {
    OFF,
    LOW,
    MEDIUM,
    HIGH,
}

/** The curve a mode is playing, and the preset it started from; null once that preset is gone. */
@Serializable @SerialName("io.github.aedev.flow.data.audio.eq.EqWorkingCopy")
data class EqWorkingCopy(
    val presetId: String?,
    val curve: EqCurve,
)

@Serializable @SerialName("io.github.aedev.flow.data.audio.eq.EqState")
data class EqState(
    val version: Int = CURRENT_VERSION,
    val enabled: Boolean = true,
    val mode: EqMode = EqMode.PARAMETRIC,
    val parametric: EqWorkingCopy = EqWorkingCopy(BuiltInEqPresets.FLAT_ID, EqCurve()),
    val graphic: EqWorkingCopy = EqWorkingCopy(null, GraphicEq.flatCurve()),
    val autoPreamp: Boolean = true,
    val bassBoost: Double = 0.0,
    val spatialSound: EqSpatialSound = EqSpatialSound.OFF,
    val userPresets: List<EqPreset> = emptyList(),
) {
    val active: EqWorkingCopy
        get() = if (mode == EqMode.PARAMETRIC) parametric else graphic

    companion object {
        const val CURRENT_VERSION = 1
    }
}

/** What the audio processors run: already resolved for bypass, bass boost and auto preamp. */
data class EqProcessingSpec(
    val enabled: Boolean,
    val preampDb: Double,
    val bands: List<EqBand>,
    val spatialSound: EqSpatialSound = EqSpatialSound.OFF,
) {
    companion object {
        val OFF = EqProcessingSpec(enabled = false, preampDb = 0.0, bands = emptyList())
    }
}
