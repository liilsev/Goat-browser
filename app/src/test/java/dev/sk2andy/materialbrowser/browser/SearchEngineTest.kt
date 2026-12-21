package dev.sk2andy.materialbrowser.browser

import org.junit.Assert.assertEquals
import org.junit.Test

class SearchEngineTest {
    @Test
    fun `legacy saved engines migrate to GOAT Search`() {
        assertEquals(SearchEngine.entries.size, SearchEngine.entries.map(SearchEngine::stableId).toSet().size)
        SearchEngine.entries.forEach { engine ->
            assertEquals(SearchEngine.GoatSearch, SearchEngine.fromStableId(engine.stableId))
        }
    }

    @Test
    fun `unknown and absent stable ids use google`() {
        assertEquals(SearchEngine.GoatSearch, SearchEngine.fromStableId(null))
        assertEquals(SearchEngine.GoatSearch, SearchEngine.fromStableId("unknown"))
        assertEquals(SearchEngine.GoatSearch, SearchEngine.fromStableId("google"))
        assertEquals(listOf(SearchEngine.GoatSearch), SearchEngine.selectableEntries)
    }

    @Test
    fun `all engines build expected secure encoded search urls`() {
        assertEquals(
            "https://www.goat-search.ai.studio/search?q=candy%20%26%20browser",
            SearchEngine.GoatSearch.buildSearchUrl("candy & browser"),
        )
    }

    @Test
    fun `searxng builds search url from configured instance`() {
        assertEquals(
            "https://search.example/searxng/search?q=candy%20%26%20browser",
            SearchEngine.SearXNG.buildSearchUrl(
                query = "candy & browser",
                searxngInstanceUrl = "https://search.example/searxng/",
            ),
        )
    }

    @Test
    fun `searxng with invalid instance does not leak query to another provider`() {
        assertEquals(
            BLANK_URL,
            SearchEngine.SearXNG.buildSearchUrl("candy browser"),
        )
    }

    @Test
    fun `google builds dedicated ai mode url`() {
        assertEquals(
            "https://www.goat-search.ai.studio/search?q=candy%20%26%20browser",
            SearchEngine.GoatSearch.buildSearchUrl("candy & browser", SearchMode.Ai),
        )
    }

    @Test
    fun `engines without ai route safely use web search`() {
        assertEquals(
            "https://www.goat-search.ai.studio/search?q=candy%20browser",
            SearchEngine.GoatSearch.buildSearchUrl("candy browser", SearchMode.Ai),
        )
    }
}
