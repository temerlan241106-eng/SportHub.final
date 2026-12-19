package com.example.sporthub.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sporthub.data.Athlete
import com.example.sporthub.viewmodel.AthletesUiState

private val SportBackground = Color(0xFF0B1220)
private val SportCard = Color(0xFF172235)
private val SportAccent = Color(0xFFC6F36A)
private val SportWhite = Color(0xFFF4F7FA)
private val SportMuted = Color(0xFF9AA9BC)

@Composable
fun AthletesScreen(
    uiState: AthletesUiState,
    onAthleteClick: (Int) -> Unit,
    onFavoritesClick: () -> Unit,
    onWorkoutTimerClick: () -> Unit,
    onSearchChange: (String) -> Unit,
    onSportSelected: (String?) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    onRetry: () -> Unit,
    onLogoutClick: () -> Unit
) {
    var showLogoutDialog by remember { mutableStateOf(false) }

    val sports = listOf(
        "Football",
        "Basketball",
        "Tennis",
        "Formula 1",
        "Gymnastics"
    )

    Scaffold(
        containerColor = SportBackground
    ) { innerPadding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(
                start = 18.dp,
                end = 18.dp,
                top = 18.dp,
                bottom = 28.dp
            ),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // HEADER
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "SPORTHUB",
                            color = SportAccent,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 3.sp
                        )

                        Text(
                            text = "Welcome to the arena",
                            color = SportWhite,
                            fontSize = 25.sp,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }

                    TextButton(
                        onClick = {
                            showLogoutDialog = true
                        }
                    ) {
                        Text(
                            text = "Sign out",
                            color = SportAccent,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            // MAIN BANNER
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(SportAccent)
                        .padding(20.dp)
                ) {
                    Text(
                        text = "YOUR SPORTS WORLD",
                        color = SportBackground,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Discover\nGreat Athletes.",
                        color = SportBackground,
                        fontSize = 29.sp,
                        lineHeight = 34.sp,
                        fontWeight = FontWeight.ExtraBold
                    )

                    Spacer(Modifier.height(12.dp))

                    Text(
                        text = "Explore athletes. Follow your favorites.",
                        color = SportBackground,
                        fontSize = 13.sp
                    )

                    Spacer(Modifier.height(16.dp))

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = onFavoritesClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SportBackground
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = "Favorites",
                                color = SportAccent
                            )
                        }

                        Button(
                            onClick = onWorkoutTimerClick,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SportWhite
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = "Timer",
                                color = SportBackground
                            )
                        }
                    }
                }
            }

            // SEARCH
            item {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onSearchChange,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(
                            text = "Search athletes...",
                            color = SportMuted
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = SportWhite,
                        unfocusedTextColor = SportWhite,
                        focusedBorderColor = SportAccent,
                        unfocusedBorderColor = SportMuted,
                        focusedContainerColor = SportCard,
                        unfocusedContainerColor = SportCard,
                        cursorColor = SportAccent
                    )
                )
            }

            // SPORTS TITLE
            item {
                Column {
                    Text(
                        text = "Explore sports",
                        color = SportWhite,
                        fontSize = 21.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Choose your favorite category",
                        color = SportMuted,
                        fontSize = 13.sp
                    )
                }
            }

            // SPORTS FILTER
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(9.dp)
                ) {
                    item {
                        SportChip(
                            title = "All",
                            selected = uiState.selectedSport == null,
                            onClick = {
                                onSportSelected(null)
                            }
                        )
                    }

                    items(sports) { sport ->
                        SportChip(
                            title = sport,
                            selected = uiState.selectedSport == sport,
                            onClick = {
                                onSportSelected(
                                    if (uiState.selectedSport == sport) {
                                        null
                                    } else {
                                        sport
                                    }
                                )
                            }
                        )
                    }
                }
            }

            // ATHLETES TITLE
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Top athletes",
                        color = SportWhite,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "${uiState.athletes.size} athletes",
                        color = SportAccent,
                        fontSize = 12.sp
                    )
                }
            }

            // LOADING / ERROR / ATHLETES
            if (uiState.isLoading) {

                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(45.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator(
                            color = SportAccent
                        )

                        Spacer(Modifier.height(12.dp))

                        Text(
                            text = "Loading athletes...",
                            color = SportMuted
                        )
                    }
                }

            } else if (uiState.error != null) {

                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(SportCard)
                            .padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "Something went wrong",
                            color = SportWhite,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(Modifier.height(8.dp))

                        Text(
                            text = uiState.error,
                            color = SportMuted
                        )

                        Spacer(Modifier.height(12.dp))

                        Button(
                            onClick = onRetry,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = SportAccent
                            )
                        ) {
                            Text(
                                text = "Try again",
                                color = SportBackground
                            )
                        }
                    }
                }

            } else if (uiState.athletes.isEmpty()) {

                item {
                    Text(
                        text = "No athletes found. Try another search.",
                        color = SportMuted,
                        modifier = Modifier.padding(20.dp)
                    )
                }

            } else {

                items(
                    items = uiState.athletes,
                    key = { athlete -> athlete.id }
                ) { athlete ->

                    AthleteCard(
                        athlete = athlete,
                        isFavorite = athlete.id in uiState.favoriteAthleteIds,
                        onClick = {
                            onAthleteClick(athlete.id)
                        },
                        onFavoriteClick = {
                            onFavoriteClick(athlete.id)
                        }
                    )
                }
            }

            // FOOTER
            item {
                Text(
                    text = "SPORTHUB  •  PLAY YOUR GAME",
                    color = SportMuted,
                    fontSize = 10.sp,
                    letterSpacing = 2.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }

    // LOGOUT CONFIRMATION
    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = {
                showLogoutDialog = false
            },
            title = {
                Text(
                    text = "Sign out?",
                    color = SportWhite
                )
            },
            text = {
                Text(
                    text = "Are you sure you want to sign out?",
                    color = SportMuted
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        onLogoutClick()
                    }
                ) {
                    Text(
                        text = "Sign out",
                        color = SportAccent
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                    }
                ) {
                    Text(
                        text = "Cancel",
                        color = SportWhite
                    )
                }
            },
            containerColor = SportCard
        )
    }
}

// SPORT FILTER CHIP
@Composable
private fun SportChip(
    title: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) SportAccent else SportCard
    ) {
        Text(
            text = title,
            modifier = Modifier.padding(
                horizontal = 15.dp,
                vertical = 11.dp
            ),
            color = if (selected) SportBackground else SportWhite,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

// ATHLETE CARD
@Composable
fun AthleteCard(
    athlete: Athlete,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = SportCard
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 3.dp
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {

            Text(
                text = athlete.sport.uppercase(),
                color = SportAccent,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )

            Spacer(Modifier.height(12.dp))

            Text(
                text = athlete.name,
                color = SportWhite,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(5.dp))

            Text(
                text = "${athlete.sport}  •  ${athlete.country}",
                color = SportAccent,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(Modifier.height(10.dp))

            Text(
                text = athlete.description,
                color = SportMuted,
                fontSize = 13.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Button(
                    onClick = onFavoriteClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(13.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isFavorite) {
                            SportAccent
                        } else {
                            SportBackground
                        }
                    )
                ) {
                    Text(
                        text = if (isFavorite) "Saved" else "Favorite",
                        color = if (isFavorite) {
                            SportBackground
                        } else {
                            SportWhite
                        },
                        fontSize = 12.sp
                    )
                }

                Button(
                    onClick = onClick,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(13.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SportAccent
                    )
                ) {
                    Text(
                        text = "View details",
                        color = SportBackground,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}