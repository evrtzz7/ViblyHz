/*
 * Copyright (C) 2025-2026 Flow | A-EDev
 * Modified for ViblyHz by evrtzz7 (https://github.com/evrtzz7/ViblyHz).
 *
 * This file is part of Flow (https://github.com/Flow-Tube/Flow).
 */

package com.viblyhz.ui.screens.home

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class HomeSubscriptionScopeTest {
    private val subs = setOf("UCa", "UCb")

    @Test
    fun `with subscriptions on Home they are boosted and nothing is hidden`() {
        val scope = HomeSubscriptionScope.of(subs, showOnHome = true)

        assertThat(scope.boosted).isEqualTo(subs)
        assertThat(scope.hidden).isEmpty()
    }

    @Test
    fun `with subscriptions off Home hides them and boosts nothing`() {
        val scope = HomeSubscriptionScope.of(subs, showOnHome = false)

        assertThat(scope.boosted).isEmpty()
        assertThat(scope.hidden).isEqualTo(subs)
    }
}
