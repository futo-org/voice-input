import org.futo.voiceinput.shared.RecordingSettings
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RecordingSettingsTest {
    private val settings = RecordingSettings(
        preferBluetoothMic = false,
        requestAudioFocus = true,
        canExpandSpace = true,
        useVADAutoStop = true
    )

    @Test fun defaultStillStopsAfter66SilentFrames() {
        assertFalse(settings.shouldAutoStop(true, 66, false))
        assertTrue(settings.shouldAutoStop(true, 67, false))
    }

    @Test fun stopsOnFirstFullFrameAtOrBeyondDelay() {
        for ((ms, frames) in listOf(500 to 17, 800 to 27, 1200 to 40, 2000 to 67, 3000 to 100)) {
            val recording = settings.copy(autoStopSilenceMs = ms)
            assertFalse("$ms ms", recording.shouldAutoStop(true, frames - 1, false))
            assertTrue("$ms ms", recording.shouldAutoStop(true, frames, false))
        }
    }

    @Test fun silenceAloneDoesNotOverrideRecordingControls() {
        assertFalse(settings.shouldAutoStop(hasTalked = false, silentFrames = 100, inhibitVAD = false))
        assertFalse(settings.shouldAutoStop(hasTalked = true, silentFrames = 100, inhibitVAD = true))
        assertFalse(settings.copy(useVADAutoStop = false).shouldAutoStop(true, 100, false))
    }
}
