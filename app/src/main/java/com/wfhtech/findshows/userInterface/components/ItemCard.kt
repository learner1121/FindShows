package com.wfhtech.findshows.userInterface.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.wfhtech.findshows.data.model.Movie
import com.wfhtech.findshows.data.model.Show


@Composable
fun ItemCard(
    item: Any,
    onClick: () -> Unit
) {
    val title = when (item) {
        is Movie -> item.title
        is Show -> item.title
        else -> ""
    }

    val poster = when (item) {
        is Movie -> item.poster
        is Show -> item.poster
        else -> null
    }
    val releaseDate = when(item){
        is Movie -> item.year
        is Show -> item.year
        else -> ""
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            poster?.let {
                AsyncImage(
                    model = it,
                    contentDescription = null,
                    modifier = Modifier.size(80.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = title, style = MaterialTheme.typography.titleMedium)
        }
        Row(Modifier.padding(horizontal = 8.dp)
            .padding(start = 8.dp)){Text("$releaseDate")}
    }
}
