
package com.example.sporthub.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sporthub.data.Athlete

private val FavoritesBackground = Color(0xFF0B1220)
private val FavoritesCard = Color(0xFF172235)
private val FavoritesAccent = Color(0xFFC6F36A)
private val FavoritesWhite = Color(0xFFF4F7FA)
private val FavoritesMuted = Color(0xFF9AA9BC)

@Composable
fun FavoritesScreen(
    athletes: List<Athlete>,
    favoriteAthleteIds: Set<Int>,
    onAthleteClick: (Int) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    onBackClick: () -> Unit
) {

    val favoriteAthletes = athletes.filter {
        it.id in favoriteAthleteIds
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FavoritesBackground)
            .padding(horizontal = 18.dp)
            .padding(top = 20.dp, bottom = 16.dp)
    ) {

        // HEADER
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "SPORTHUB",
                    color = FavoritesAccent,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Text(
                    text = "My Favorites",
                    color = FavoritesWhite,
                    fontSize = 27.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            TextButton(
                onClick = onBackClick
            ) {
                Text(
                    text = "Back",
                    color = FavoritesAccent,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        Spacer(Modifier.height(24.dp))

        // FAVORITES SUMMARY
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(FavoritesAccent)
                .padding(20.dp)
        ) {
            Text(
                text = "YOUR COLLECTION",
                color = FavoritesBackground,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = "${favoriteAthletes.size}",
                color = FavoritesBackground,
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Text(
                text = if (favoriteAthletes.size == 1) {
                    "Athlete saved"
                } else {
                    "Athletes saved"
                },
                color = FavoritesBackground,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium
            )
        }

        Spacer(Modifier.height(24.dp))

        // SECTION TITLE
        Text(
            text = "Saved athletes",
            color = FavoritesWhite,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(14.dp))

        // EMPTY STATE
        if (favoriteAthletes.isEmpty()) {

            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(20.dp))
                    .background(FavoritesCard),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "No favorites yet",
                        color = FavoritesWhite,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Explore athletes and add them to your favorites list.",
                        color = FavoritesMuted,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(Modifier.height(8.dp))

                    Button(
                        onClick = onBackClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = FavoritesAccent
                        ),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text(
                            text = "Explore athletes",
                            color = FavoritesBackground,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

        } else {

            // FAVORITES LIST
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(14.dp),
                contentPadding = PaddingValues(bottom = 20.dp)
            ) {
                items(
                    items = favoriteAthletes,
                    key = { athlete -> athlete.id }
                ) { athlete ->

                    AthleteCard(
                        athlete = athlete,
                        isFavorite = true,
                        onClick = {
                            onAthleteClick(athlete.id)
                        },
                        onFavoriteClick = {
                            onFavoriteClick(athlete.id)
                        }
                    )
                }
            }
        }
    }
}
