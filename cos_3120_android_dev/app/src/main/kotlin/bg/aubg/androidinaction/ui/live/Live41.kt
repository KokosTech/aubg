package bg.aubg.androidinaction.ui.live

import android.Manifest
import android.graphics.Bitmap
import androidx.activity.compose.LocalActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import bg.aubg.androidinaction.ui.CameraAccess
import bg.aubg.androidinaction.ui.cameraAccess
import bg.aubg.androidinaction.ui.hasCameraPermission
import bg.aubg.androidinaction.ui.openAppSettings

// The code we write together in Class 4.1.

@Composable
fun LiveCamera() {
    val context = LocalContext.current
    val activity = LocalActivity.current
    var access by remember { mutableStateOf(context.cameraAccess()) }
    var photo by remember { mutableStateOf<Bitmap?>(null) }
    val takePhoto = rememberLauncherForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        photo = bitmap
    }
    val askCamera = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        access = if (granted) {
            CameraAccess.Granted
        } else {
            CameraAccess.Denied(
                canAskAgain = activity?.shouldShowRequestPermissionRationale(Manifest.permission.CAMERA) ?: false
            )
        }
        if (granted) takePhoto.launch(null)
    }
    LifecycleEventEffect(Lifecycle.Event.ON_RESUME) {
        if (context.hasCameraPermission()) access = CameraAccess.Granted
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        photo?.let {
            Image(it.asImageBitmap(), contentDescription = "Your photo", modifier = Modifier.size(240.dp))
        }
        LiveCameraButton(
            access = access,
            onTakePhoto = { takePhoto.launch(null) },
            onAsk = { askCamera.launch(Manifest.permission.CAMERA) },
            onOpenSettings = { context.openAppSettings() },
        )
    }
}

@Preview(showBackground = true)
@Composable
fun LiveCameraPreview() {
    LiveCamera()
}

@Composable
fun LiveCameraButton(
    access: CameraAccess,
    onTakePhoto: () -> Unit,
    onAsk: () -> Unit,
    onOpenSettings: () -> Unit,
) {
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

@Preview(showBackground = true, heightDp = 120)
@Composable
fun LiveGrantedPreview() {
    Column { LiveCameraButton(CameraAccess.Granted, onTakePhoto = {}, onAsk = {}, onOpenSettings = {}) }
}

@Preview(showBackground = true, heightDp = 120)
@Composable
fun LiveCanAskPreview() {
    Column { LiveCameraButton(CameraAccess.Denied(canAskAgain = true), onTakePhoto = {}, onAsk = {}, onOpenSettings = {}) }
}

@Preview(showBackground = true, heightDp = 120)
@Composable
fun LiveNeverAgainPreview() {
    Column { LiveCameraButton(CameraAccess.Denied(canAskAgain = false), onTakePhoto = {}, onAsk = {}, onOpenSettings = {}) }
}
