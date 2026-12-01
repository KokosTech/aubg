package bg.aubg.androidinaction.hal

import android.app.Activity
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import kotlin.math.abs
import kotlin.math.sqrt

const val THRESHOLD = 12f // the accelerometer reads about 9.8 m/s²
const val TIMEOUT = 700_000_000L // how one long shake counts once (usually people put values between 700-750ms)

class ShakeDetector(
    context: Context,
    private val onShake: () -> Unit,
) : Activity(), SensorEventListener {

    private val sensorManager = context.getSystemService(SensorManager::class.java)
    private val accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)

    private var armed = true
    private var lastAbove = 0L

    fun start() {
        armed = true
        sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_UI)
    }

    fun stop() = sensorManager.unregisterListener(this)

    // https://www.youtube.com/watch?v=AOV9CrYAexQ
    // https://stackoverflow.com/questions/2317428/how-to-refresh-app-upon-shaking-the-device
    override fun onSensorChanged(event: SensorEvent) {
        val (x, y, z) = event.values
        val excess = abs(sqrt(x * x + y * y + z * z) - SensorManager.GRAVITY_EARTH)
        if (excess > THRESHOLD) {
            lastAbove = event.timestamp
            if (armed) { armed = false; onShake() }
        } else if (!armed && event.timestamp - lastAbove > TIMEOUT) {
            armed = true
        }
    }

    // template
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
}