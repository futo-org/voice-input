package org.futo.voiceinput.settings.pages

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import org.futo.voiceinput.R
import org.futo.voiceinput.settings.AUTO_STOP_SILENCE_MS
import org.futo.voiceinput.settings.ENABLE_ANIMATIONS
import org.futo.voiceinput.settings.ENABLE_SOUND
import org.futo.voiceinput.settings.IS_VAD_ENABLED
import org.futo.voiceinput.settings.NavigationItem
import org.futo.voiceinput.settings.NavigationItemStyle
import org.futo.voiceinput.settings.PREFER_BT_MIC
import org.futo.voiceinput.settings.REQUEST_AUDIO_FOCUS
import org.futo.voiceinput.settings.ScreenTitle
import org.futo.voiceinput.settings.SettingRadio
import org.futo.voiceinput.settings.SettingToggleDataStore
import org.futo.voiceinput.settings.SettingToggleDataStoreItem
import org.futo.voiceinput.settings.SettingsRootList
import org.futo.voiceinput.settings.SettingsViewModel
import org.futo.voiceinput.settings.Tip
import org.futo.voiceinput.settings.TipKind
import org.futo.voiceinput.settings.useDataStore

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun InputScreen(
    settingsViewModel: SettingsViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val autoStop = useDataStore(IS_VAD_ENABLED)

    SettingsRootList {
        ScreenTitle(title = stringResource(id = R.string.input_options), showBack = true, navController = navController)

        NavigationItem(
            title = stringResource(R.string.testing_menu),
            subtitle = stringResource(R.string.try_out_voice_input),
            style = NavigationItemStyle.Misc,
            navigate = { navController.navigate("testing") }
        )

        SettingToggleDataStore(
            stringResource(R.string.sounds),
            ENABLE_SOUND,
            subtitle = stringResource(R.string.will_play_a_sound_when_started_cancelled),
            disabledSubtitle = stringResource(R.string.will_not_play_sounds_when_started_cancelled)
        )

        SettingToggleDataStore(
            stringResource(R.string.animations),
            ENABLE_ANIMATIONS
        )

        SettingToggleDataStore(
            stringResource(R.string.prefer_bt_device),
            PREFER_BT_MIC
        )

        SettingToggleDataStore(
            stringResource(R.string.request_audio_focus),
            REQUEST_AUDIO_FOCUS
        )

        Spacer(modifier = Modifier.height(32.dp))

        Tip(stringResource(R.string.stop_on_silence_info), TipKind.Info)
        SettingToggleDataStoreItem(stringResource(R.string.stop_on_silence), autoStop)

        val delays = listOf(500, 800, 1200, 2000, 3000)
        SettingRadio(
            stringResource(R.string.auto_stop_silence_duration),
            delays,
            delays.map { ms ->
                val label = if (ms == AUTO_STOP_SILENCE_MS.default) {
                    R.string.auto_stop_seconds_default
                } else {
                    R.string.auto_stop_seconds
                }
                stringResource(label, ms / 1000f)
            },
            AUTO_STOP_SILENCE_MS,
            disabled = !autoStop.value
        )
    }
}
