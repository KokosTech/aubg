package bg.aubg.androidinaction.ui

import android.Manifest
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AboutScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AboutViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val activity = LocalActivity.current
    val takePhoto = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        viewModel.onPhotoTaken(bitmap)
    }
    val askCamera = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        // Step 4: after a first "no", Android says "explain and ask again". After a final "no", it doesn't
        viewModel.onCameraAnswer(
            granted,
            canAskAgain = activity?.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) ?: false,
        )
        if (granted) takePhoto.launch(null)
    }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        viewModel.onScreenResumed()
    }

    Column(modifier.fillMaxSize().padding(16.dp)) {
        // The arrow only reports the tap. AppNavHost decides what it does
        IconButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }
        Text("About", style = MaterialTheme.typography.titleLarge)
        Text("The dog breeds come from TheDogAPI.")

        OutlinedTextField(
            value = uiState.petName,
            onValueChange = { viewModel.onPetNameChange(it) },
            label = { Text("Your pet's name") },
            modifier = Modifier.padding(top = 24.dp),
        )

        Text("Your dog", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 24.dp))
        uiState.photo?.let {
            Image(it.asImageBitmap(), contentDescription = "Your dog", modifier = Modifier.size(200.dp))
        }
        CameraButton(
            access = uiState.access,
            onTakePhoto = { takePhoto.launch(null) },
            onAsk = { askCamera.launch(Manifest.permission.CAMERA) },
            onOpenSettings = { context.openAppSettings() },
        )
    }
}

@Composable
fun CameraButton(
    access: CameraAccess,
    onTakePhoto: () -> Unit,
    onAsk: () -> Unit,
    onOpenSettings: () -> Unit,
) {
    // Step 3: one screen per answer. The compiler checks we've got them all
    when (access) {
        CameraAccess.Granted -> Button(onClick = onTakePhoto) { Text("Take a photo") }
        is CameraAccess.Denied -> if (access.canAskAgain) {
            Text("The camera's only used for your dog's photo.")
            Button(onClick = onAsk) { Text("Allow the camera") }
        } else {
            Text("The camera's turned off for this app.")
            Button(onClick = onOpenSettings) { Text("Open Settings") }
        }
    }
}

// Step 3: three previews, three different screens
@Preview(showBackground = true, heightDp = 120)
@Composable
fun CameraGrantedPreview() {
    Column { CameraButton(CameraAccess.Granted, onTakePhoto = {}, onAsk = {}, onOpenSettings = {}) }
}

@Preview(showBackground = true, heightDp = 120)
@Composable
fun CameraCanAskPreview() {
    Column { CameraButton(CameraAccess.Denied(canAskAgain = true), onTakePhoto = {}, onAsk = {}, onOpenSettings = {}) }
}

@Preview(showBackground = true, heightDp = 120)
@Composable
fun CameraNeverAgainPreview() {
    Column { CameraButton(CameraAccess.Denied(canAskAgain = false), onTakePhoto = {}, onAsk = {}, onOpenSettings = {}) }
}
