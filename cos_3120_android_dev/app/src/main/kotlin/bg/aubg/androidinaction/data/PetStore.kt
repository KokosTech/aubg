package bg.aubg.androidinaction.data

import android.content.Context
import androidx.core.content.edit

/** Keeps your pet's name on the phone, even after the app's closed. */
class PetStore(context: Context) {
    private val prefs = context.getSharedPreferences("pet", Context.MODE_PRIVATE)

    fun loadName(): String = prefs.getString("name", "") ?: ""

    fun saveName(name: String) {
        prefs.edit { putString("name", name) }
    }
}
