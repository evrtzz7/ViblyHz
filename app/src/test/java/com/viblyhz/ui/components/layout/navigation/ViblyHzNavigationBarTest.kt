package com.viblyhz.ui.components.layout.navigation

import android.app.Application
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.common.truth.Truth.assertThat
import com.viblyhz.R
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [34], application = Application::class, qualifiers = "w411dp-h891dp")
class ViblyHzNavigationBarTest {
    @get:Rule
    val rule = createComposeRule()

    private val context = ApplicationProvider.getApplicationContext<Application>()
    private val selections = mutableListOf<ViblyHzTab>()

    private fun label(tab: ViblyHzTab) = context.getString(tab.labelRes)

    private fun setBar(
        tabs: List<ViblyHzTab>,
        selected: ViblyHzTab,
    ) {
        rule.setContent {
            MaterialTheme {
                ViblyHzNavigationBar(tabs = tabs, selectedTab = selected, onTabSelected = { selections += it })
            }
        }
    }

    @Test
    fun `the selected tab is announced as selected and the others are not`() {
        setBar(ViblyHzTab.entries.take(5), selected = ViblyHzTab.Music)

        rule.onNodeWithText(label(ViblyHzTab.Music)).assertIsSelected()
        rule.onNodeWithText(label(ViblyHzTab.Home)).assertIsNotSelected()
    }

    @Test
    fun `each tab is announced once`() {
        setBar(ViblyHzTab.entries.take(5), selected = ViblyHzTab.Home)

        rule
            .onNodeWithText(label(ViblyHzTab.Home))
            .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.ContentDescription))
    }

    @Test
    fun `five tabs fit the bar without an overviblyhz`() {
        setBar(ViblyHzTab.entries.take(5), selected = ViblyHzTab.Home)

        rule.onAllNodesWithText(context.getString(R.string.nav_more)).assertCountEquals(0)
    }

    @Test
    fun `tabs past the fourth move behind More and still navigate`() {
        setBar(ViblyHzTab.entries, selected = ViblyHzTab.Home)

        rule.onAllNodesWithText(label(ViblyHzTab.Library)).assertCountEquals(0)
        rule.onNodeWithText(context.getString(R.string.nav_more)).performClick()
        rule.onNodeWithText(label(ViblyHzTab.Explore)).performClick()

        assertThat(selections).containsExactly(ViblyHzTab.Explore)
    }

    @Test
    fun `More reads as selected while an overviblyhz tab is current`() {
        setBar(ViblyHzTab.entries, selected = ViblyHzTab.Search)

        rule.onNodeWithText(context.getString(R.string.nav_more)).assertIsSelected()
    }
}
