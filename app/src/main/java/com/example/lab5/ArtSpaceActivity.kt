package com.example.lab5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab5.ui.theme.Lab5Theme

/** Описание картины в галерее. */
data class Artwork(
    @param:DrawableRes val imageRes: Int,
    val title: String,
    val artist: String,
    val year: String,
    val description: String
)

internal val artCollection = listOf(
    Artwork(
        imageRes = R.drawable.art1,
        title = "«Счёт пришёл»",
        artist = "Неизвестный официант",
        year = "2026",
        description = "Масло, QR-код, отчаяние. Шедевр запечатлел момент, когда чек оказался длиннее самой жизни."
    ),
    Artwork(
        imageRes = R.drawable.art2,
        title = "«Кот-меценат»",
        artist = "Мастер из службы доставки",
        year = "2025",
        description = "Кот уснул на чеке и требует 25% за моральный ущерб. Монеты уже списаны автоматически."
    ),
    Artwork(
        imageRes = R.drawable.art3,
        title = "«Мона Лиза ждёт сдачу»",
        artist = "Неизвестный нейросетевой Леонардо",
        year = "2024",
        description = "Улыбка означает, что чаевые уже списаны, а заказ ещё нет. Загадка века."
    )
)

internal fun nextArtIndex(current: Int, size: Int): Int =
    if (size <= 0) 0 else (current + 1) % size

internal fun previousArtIndex(current: Int, size: Int): Int =
    if (size <= 0) 0 else (current - 1 + size) % size

/**
 * Активность №3 — картинная галерея (Art Space из Unit 2),
 * коллекция «Шедевры эпохи QR-кодов».
 */
class ArtSpaceActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab5Theme {
                ArtSpaceScreen()
            }
        }
    }
}

@Composable
fun ArtSpaceScreen() {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            ArtSpaceLayout(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
            LabNav(
                current = "art",
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun ArtSpaceLayout(modifier: Modifier = Modifier) {
    var currentIndex by rememberSaveable { mutableStateOf(0) }
    val artwork = artCollection[currentIndex]

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Картинная галерея",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = "«Шедевры эпохи QR-кодов»",
            fontSize = 14.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(16.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp),
            border = BorderStroke(4.dp, MaterialTheme.colorScheme.outline),
            shadowElevation = 8.dp
        ) {
            Image(
                painter = painterResource(artwork.imageRes),
                contentDescription = artwork.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
            )
        }

        Spacer(Modifier.height(14.dp))
        Text(
            text = artwork.title,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )
        Text(
            text = "${artwork.artist}, ${artwork.year} г.",
            fontSize = 13.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = artwork.description,
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            OutlinedButton(
                onClick = {
                    currentIndex = previousArtIndex(currentIndex, artCollection.size)
                }
            ) {
                Text("Назад")
            }
            Text(
                text = "${currentIndex + 1} / ${artCollection.size}",
                fontSize = 14.sp,
                modifier = Modifier.align(Alignment.CenterVertically)
            )
            Button(
                onClick = {
                    currentIndex = nextArtIndex(currentIndex, artCollection.size)
                }
            ) {
                Text("Вперёд")
            }
        }

        Spacer(Modifier.height(12.dp))
        Text(
            text = "Репродукции одобрены нейросетью. Оригиналы — нет.",
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ArtSpacePreview() {
    Lab5Theme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            ArtSpaceLayout(modifier = Modifier.fillMaxSize())
        }
    }
}
