package com.example.campus360.ui

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import com.example.campus360.uip.search.SearchScreen
import org.junit.Rule
import org.junit.Test

class SearchScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun searchScreen_invalidInput_showsErrorMessage() {
        composeTestRule.setContent {
            SearchScreen(
                onShowMap = { _, _ -> },
                onBack = {}
            )
        }

        // Type invalid FROM location
        composeTestRule
            .onNodeWithText("Type room name (e.g. J101)")
            .performTextInput("INVALID_ROOM")

        // Check error message is shown
        composeTestRule
            .onNodeWithText("Invalid room")
            .assertIsDisplayed()
    }
}
