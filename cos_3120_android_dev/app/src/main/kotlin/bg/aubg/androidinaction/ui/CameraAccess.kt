package bg.aubg.androidinaction.ui

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.core.content.ContextCompat

/** Can we use the camera? Yes, or no. And if no: can we still ask? */
sealed interface CameraAccess {
    data object Granted : CameraAccess
    data class Denied(val canAskAgain: Boolean) : CameraAccess
}

/** Do we have the camera right now? */
fun Context.hasCameraPermission(): Boolean =
    ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED

/** Where we start. Not allowed yet means we can still ask. */
fun Context.cameraAccess(): CameraAccess =
    if (hasCameraPermission()) CameraAccess.Granted else CameraAccess.Denied(canAskAgain = true)

/** Opens our app's page in Settings. The only way back from a final "no". */
fun Context.openAppSettings() {
    startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", packageName, null)))
}
