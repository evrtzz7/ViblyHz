/*
 * Copyright (C) 2025-2026 Flow | A-EDev
 * Modified for ViblyHz by evrtzz7 (https://github.com/evrtzz7/ViblyHz).
 *
 * This file is part of Flow (https://github.com/Flow-Tube/Flow).
 *
 * This recommendation algorithm (ViblyHzNeuroEngine) is the intellectual property
 * of the ViblyHz project. Any use of this code in other projects must
 * explicitly credit "ViblyHz Android Client" and link back to the original repository.
 */

package com.viblyhz.data.recommendation

import kotlinx.serialization.json.JsonElement

/** Everything a rank pass reads besides its candidates, as a Home snapshot stores it. */
internal data class NeuroDiagnosticState(
    val brain: JsonElement,
    val categories: NeuroCategoryStore.CategoryIndex,
    val coWatch: NeuroCoWatchStore.CoWatchIndex,
)
