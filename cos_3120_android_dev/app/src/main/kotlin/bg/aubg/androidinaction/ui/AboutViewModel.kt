package bg.aubg.androidinaction.ui

import android.app.Application
import android.graphics.Bitmap
import androidx.lifecycle.AndroidViewModel
import bg.aubg.androidinaction.DogApp
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class AboutViewModel(application: Application) : AndroidViewModel(application) {

    private val petStore = getApplication<DogApp>().petStore

    // Steps 6 and 7: the photo lives here. The ViewModel survives turning the phone, but not closing the app.
    // The pet's name is read back from PetStore, so it survives both
    private val _uiState = MutableStateFlow(
        AboutUiState(access = application.cameraAccess(), petName = petStore.loadName())
    )
    val uiState: StateFlow<AboutUiState> = _uiState.asStateFlow()

    fun onPetNameChange(name: String) {
        _uiState.update { it.copy(petName = name) }
        petStore.saveName(name)
    }

    fun onCameraAnswer(granted: Boolean, canAskAgain: Boolean) {
        _uiState.update {
            it.copy(access = if (granted) CameraAccess.Granted else CameraAccess.Denied(canAskAgain))
        }
    }

    // Back from Settings: only ever upgrade, never downgrade.
    // Step 8: taking a permission away closes the app, so the screen starts fresh and the photo's gone
    fun onScreenResumed() {
        if (getApplication<Application>().hasCameraPermission()) {
            _uiState.update { it.copy(access = CameraAccess.Granted) }
        }
    }

    fun onPhotoTaken(photo: Bitmap?) {
        if (photo != null) _uiState.update { it.copy(photo = photo) }
    }
}
