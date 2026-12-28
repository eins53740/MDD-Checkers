package com.bdias.mddcheckers.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.bdias.mddcheckers.R

@Composable
fun HomeScreen(
    onPlayClick: () -> Unit,
    onFamiliesClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onAboutClick: () -> Unit
) {
    Scaffold { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.displayLarge,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = stringResource(R.string.home_subtitle),
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(48.dp))

            HomeMenuButton(
                text = stringResource(R.string.menu_play),
                icon = { Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(24.dp)) },
                onClick = onPlayClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            HomeMenuButton(
                text = stringResource(R.string.menu_families),
                icon = { Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(24.dp)) },
                onClick = onFamiliesClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            HomeMenuButton(
                text = stringResource(R.string.menu_settings),
                icon = { Icon(Icons.Default.Settings, contentDescription = null, modifier = Modifier.size(24.dp)) },
                onClick = onSettingsClick
            )

            Spacer(modifier = Modifier.height(16.dp))

            HomeMenuButton(
                text = stringResource(R.string.menu_about),
                icon = { Icon(Icons.Default.Info, contentDescription = null, modifier = Modifier.size(24.dp)) },
                onClick = onAboutClick
            )
        }
    }
}

@Composable
private fun HomeMenuButton(
    text: String,
    icon: @Composable () -> Unit,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        contentPadding = ButtonDefaults.ButtonWithIconContentPadding
    ) {
        icon()
        Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}
