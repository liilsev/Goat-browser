package dev.sk2andy.materialbrowser.browser

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import dev.sk2andy.materialbrowser.data.BrowserSessionStore
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class BrowserControllerStartupHomeInstrumentedTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(ComponentActivity::class.java)

    private var controller: BrowserController? = null

    @After
    fun tearDown() {
        activityRule.scenario.onActivity { activity ->
            controller?.destroy()
            controller = null
            activity.getSharedPreferences(
                BrowserSessionStore.PREFERENCES_NAME,
                Context.MODE_PRIVATE,
            ).edit().clear().commit()
        }
    }

    @Test
    fun startupHomeNavigatesRestoredTabDirectlyToGoatSearch() {
        activityRule.scenario.onActivity { activity ->
            val restoredTab = BrowserTab(
                id = "restored",
                lastAccessedAt = 1L,
                url = "https://example.com",
            )
            BrowserSessionStore(activity).saveTabsImmediately(
                tabs = listOf(restoredTab),
                selectedTabId = restoredTab.id,
            )
            val browserController = BrowserController(activity).also { controller = it }

            assertTrue(browserController.openNormalHome())

            assertEquals(1, browserController.activeTabs.size)
            assertTrue(browserController.activeTabs.any { it.id == restoredTab.id })
            assertEquals(GOAT_SEARCH_HOME_URL, browserController.selectedTab.url)

            assertTrue(browserController.openNormalHome())

            assertEquals(1, browserController.activeTabs.size)
            assertEquals(GOAT_SEARCH_HOME_URL, browserController.selectedTab.url)
        }
    }

    @Test
    fun startupHomeUsesSelectedTabEvenWithMoreThanFiftyRestoredTabs() {
        activityRule.scenario.onActivity { activity ->
            val restoredTabs = List(51) { index ->
                BrowserTab(
                    id = "restored-$index",
                    lastAccessedAt = index.toLong() + 1L,
                    url = "https://example.com/$index",
                )
            }
            val selectedTab = restoredTabs.last()
            BrowserSessionStore(activity).saveTabsImmediately(
                tabs = restoredTabs,
                selectedTabId = selectedTab.id,
            )
            val browserController = BrowserController(activity).also { controller = it }

            assertTrue(browserController.openNormalHome())

            assertEquals(51, browserController.activeTabs.size)
            assertEquals(selectedTab.id, browserController.selectedTabId)
            assertEquals(GOAT_SEARCH_HOME_URL, browserController.selectedTab.url)
        }
    }
}
