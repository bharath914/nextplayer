package dev.anilbeesetti.nextplayer.feature.videopicker.composables

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import dev.anilbeesetti.nextplayer.core.ui.theme.meta

/** One quiet line of figures such as size and resolution, joined with a middle dot. */
@Composable
fun MetaText(parts: List<String>, modifier: Modifier = Modifier) {
    if (parts.isEmpty()) return
    Text(
        text = parts.joinToString(separator = " · "),
        style = MaterialTheme.typography.meta,
        color = LocalContentColor.current,
        maxLines = 2,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier,
    )
}
