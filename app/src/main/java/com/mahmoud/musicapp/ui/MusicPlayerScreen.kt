package com.mahmoud.musicapp.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mahmoud.musicapp.MusicViewModel
import com.mahmoud.musicapp.Song

@Composable
fun MusicPlayerScreen() {
    val viewModel: MusicViewModel = viewModel()
    val songs by viewModel.songs.collectAsState(emptyList())
    val currentSong by viewModel.currentSong.collectAsState(null as Song?)
    val isPlaying by viewModel.isPlaying.collectAsState(false)

    Scaffold(
        bottomBar = {
            if (currentSong != null) {
                MiniPlayerBar(
                    song = currentSong!!,
                    isPlaying = isPlaying,
                    onPlayPauseClick = { viewModel.togglePlayPause() },
                    onExpandClick = { viewModel.expandPlayer() }
                )
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            TopAppBar(
                title = { Text("مكتبتي الموسيقية") },
                colors = TopAppBarDefaults.mediumTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(songs) { song ->
                    SongRow(
                        song = song,
                        isSelected = currentSong?.id == song.id,
                        onClick = { viewModel.selectSong(song) }
                    )
                }
            }
        }
    }
}

@Composable
fun SongRow(
    song: Song,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .background(
                color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                shape = MaterialTheme.shapes.medium
            )
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = androidx.compose.material.icons.Icons.Default.MusicNote,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
        Column(modifier = Modifier.weight(1f).padding(start = 16.dp)) {
            Text(
                text = song.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = song.artist,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        Icon(
            imageVector = androidx.compose.material.icons.Icons.Default.PlayCircleOutline,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun MiniPlayerBar(
    song: Song,
    isPlaying: Boolean,
    onPlayPauseClick: () -> Unit,
    onExpandClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .background(MaterialTheme.colorScheme.surfaceContainerHighest),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = androidx.compose.material.icons.Icons.Default.Album,
            contentDescription = null,
            modifier = Modifier.size(48.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        Column(modifier = Modifier.weight(1f).padding(start = 12.dp)) {
            Text(text = song.title, style = MaterialTheme.typography.titleMedium, maxLines = 1)
            Text(text = song.artist, style = MaterialTheme.typography.bodySmall, maxLines = 1)
        }
        IconButton(onClick = onPlayPauseClick) {
            Icon(
                imageVector = if (isPlaying) androidx.compose.material.icons.Icons.Default.Pause else androidx.compose.material.icons.Icons.Default.PlayArrow,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
        IconButton(onClick = onExpandClick) {
            Icon(
                imageVector = androidx.compose.material.icons.Icons.Default.ExpandLess,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        }
    }
}
