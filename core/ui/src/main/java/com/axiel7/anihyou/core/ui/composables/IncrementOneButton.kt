package com.axiel7.anihyou.core.ui.composables

import androidx.compose.animation.animateColor
import androidx.compose.animation.core.updateTransition
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.axiel7.anihyou.core.resources.R
import com.axiel7.anihyou.core.ui.theme.AniHyouTheme

@Composable
fun IncrementOneButton(
    onClickPlus: (Int) -> Unit,
    blockPlus: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    singleEpisode: Boolean = false
) {
    // One tap sends one request. Keep a local guard so rapid double taps cannot
    // start a second request before the ViewModel's disabled state is recomposed.
    var requestStarted by remember { mutableStateOf(false) }

    LaunchedEffect(enabled) {
        if (enabled) requestStarted = false
    }

    val isBusy = !enabled || requestStarted
    val transition = updateTransition(isBusy)
    val containerColor by transition.animateColor {
        if (it) MaterialTheme.colorScheme.tertiaryContainer
        else MaterialTheme.colorScheme.primaryContainer
    }
    val contentColor by transition.animateColor {
        if (it) MaterialTheme.colorScheme.onTertiaryContainer
        else MaterialTheme.colorScheme.onPrimaryContainer
    }

    FilledTonalButton(
        onClick = {
            if (enabled && !requestStarted) {
                requestStarted = true
                blockPlus()
                onClickPlus(1)
            }
        },
        enabled = enabled && !requestStarted,
        modifier = modifier,
        shapes = ButtonDefaults.shapes(),
        colors = ButtonDefaults.filledTonalButtonColors(
            containerColor = containerColor,
            contentColor = contentColor,
        )
    ) {
        if (singleEpisode) {
            Icon(
                painter = painterResource(id = R.drawable.check_24),
                contentDescription = stringResource(R.string.add),
                modifier = Modifier.size(18.dp)
            )
        } else {
            Text(text = stringResource(R.string.plus_one))
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun IncrementOneButtonPreview() {
    AniHyouTheme {
        IncrementOneButton(
            onClickPlus = {},
            blockPlus = {},
        )
    }
}
