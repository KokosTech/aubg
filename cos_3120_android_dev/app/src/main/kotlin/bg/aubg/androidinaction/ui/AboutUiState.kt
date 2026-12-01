package bg.aubg.androidinaction.ui

import android.graphics.Bitmap

/** Everything the About screen shows. */
data class AboutUiState(
    val access: CameraAccess,
    val photo: Bitmap? = null,
    val petName: String = "",
)
