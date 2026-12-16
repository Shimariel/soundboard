package com.shimariel.soundboard

import android.media.AudioAttributes
import android.media.SoundPool
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme.colorScheme

data class SoundItem(val title: String, val resId: Int)

class MainActivity : ComponentActivity() {

    private val soundPool: SoundPool = SoundPool.Builder()
        .setMaxStreams(4)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_MEDIA)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
        )
        .build()

    private val loadedSounds = mutableMapOf<Int, Int>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val sounds = listOf(
            SoundItem("Boing", R.raw.boing),
            SoundItem("Tada", R.raw.tada),
            SoundItem("Honk", R.raw.honk),
            SoundItem("Wobble", R.raw.wobble),
            SoundItem("Zap", R.raw.zap),
            SoundItem("Pop", R.raw.pop),
        )
        sounds.forEach { loadedSounds[it.resId] = soundPool.load(this, it.resId, 1) }

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = colorScheme.background) {
                    SoundboardGrid(
                        sounds = sounds,
                        onPlay = { item -> play(item.resId) }
                    )
                }
            }
        }
    }

    private fun play(resId: Int) {
        loadedSounds[resId]?.let { soundPool.play(it, 1f, 1f, 1, 0, 1f) }
    }

    override fun onDestroy() {
        super.onDestroy()
        soundPool.release()
    }
}

@Composable
fun SoundboardGrid(sounds: List<SoundItem>, onPlay: (SoundItem) -> Unit) {
    var pressed by remember { mutableStateOf<SoundItem?>(null) }

    LazyVerticalGrid(
        columns = GridCells.Adaptive(minSize = 140.dp),
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        items(sounds) { sound ->
            SoundTile(
                sound = sound,
                isPressed = pressed == sound,
                onPressed = { isDown ->
                    pressed = if (isDown) sound else null
                    if (isDown) onPlay(sound)
                }
            )
        }
    }
}

@Composable
fun SoundTile(sound: SoundItem, isPressed: Boolean, onPressed: (Boolean) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = if (isPressed) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clickable { onPressed(true) },
    ) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = sound.title,
                style = MaterialTheme.typography.titleLarge,
                color = if (isPressed) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}
