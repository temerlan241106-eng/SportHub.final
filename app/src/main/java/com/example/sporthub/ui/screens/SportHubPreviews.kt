
package com.example.sporthub.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.sporthub.data.Athlete
import com.example.sporthub.ui.theme.SportHubTheme
import com.example.sporthub.viewmodel.AthletesUiState

private val previewAthlete = Athlete(
    id = 1,
    name = "Cristiano Ronaldo",
    sport = "Football",
    country = "Portugal",
    description = "Professional football player."
)

@Preview(showBackground = true)
@Composable
fun AthleteCardPreview() {
    SportHubTheme {
        AthleteCard(
            athlete = previewAthlete,
            isFavorite = false,
            onClick = {},
            onFavoriteClick = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SportHubPreview() {
    SportHubTheme {
        AthletesScreen(
            uiState = AthletesUiState(
                athletes = listOf(previewAthlete)
            ),
            onAthleteClick = {},
            onWorkoutTimerClick = {},
            onFavoritesClick = {},
            onSearchChange = {},
            onSportSelected = {},
            onFavoriteClick = {},
            onRetry = {},
            onLogoutClick = {}
        )
    }
}

@Preview(
    showBackground = true,
    name = "Dark Mode Preview"
)
@Composable
fun SportHubDarkPreview() {
    SportHubTheme(darkTheme = true) {
        AthleteCard(
            athlete = previewAthlete,
            isFavorite = true,
            onClick = {},
            onFavoriteClick = {}
        )
    }
}
