package com.viblyhz.innertube.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable @SerialName("io.github.aedev.flow.innertube.models.response.GetTranscriptResponse")
data class GetTranscriptResponse(
    val actions: List<Action>?,
) {
    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Action")
    data class Action(
        val updateEngagementPanelAction: UpdateEngagementPanelAction,
    ) {
        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.UpdateEngagementPanelAction")
        data class UpdateEngagementPanelAction(
            val content: Content,
        ) {
            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Content")
            data class Content(
                val transcriptRenderer: TranscriptRenderer,
            ) {
                @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TranscriptRenderer")
                data class TranscriptRenderer(
                    val body: Body,
                ) {
                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Body")
                    data class Body(
                        val transcriptBodyRenderer: TranscriptBodyRenderer,
                    ) {
                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TranscriptBodyRenderer")
                        data class TranscriptBodyRenderer(
                            val cueGroups: List<CueGroup>,
                        ) {
                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.CueGroup")
                            data class CueGroup(
                                val transcriptCueGroupRenderer: TranscriptCueGroupRenderer,
                            ) {
                                @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TranscriptCueGroupRenderer")
                                data class TranscriptCueGroupRenderer(
                                    val cues: List<Cue>,
                                ) {
                                    @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.Cue")
                                    data class Cue(
                                        val transcriptCueRenderer: TranscriptCueRenderer,
                                    ) {
                                        @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.TranscriptCueRenderer")
                                        data class TranscriptCueRenderer(
                                            val cue: SimpleText,
                                            val startOffsetMs: Long,
                                            val durationMs: Long,
                                        ) {
                                            @Serializable @SerialName("io.github.aedev.flow.innertube.models.response.SimpleText")
                                            data class SimpleText(
                                                val simpleText: String,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
