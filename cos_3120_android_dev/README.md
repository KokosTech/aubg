# Task for Final Project - Shake for a Random Breed

## Reason for picked values

As described in the code with comments - the values were picked from someone else (smarter) who's
done the math already - https://stackoverflow.com/questions/2317428, as also mentioned in a Kotlin
conf talk - https://www.youtube.com/watch?v=AOV9CrYAexQ

- 700-750ms is considered long enough for a mid-to-long shake that keeps away false-positives
- 10-12g is also used by many as a force required for such a shake 

## Copy Pasted Instructions (for me)

What you'll build: shake the phone and a random breed pops up in a dialog.

Guidelines:

- Docs: Sensors overview and Motion sensors (the accelerometer):
  https://developer.android.com/develop/sensors-and-location/sensors/sensors_overview and
  https://developer.android.com/develop/sensors-and-location/sensors/sensors_motion
- Listen only while the screen's showing. Look up LifecycleResumeEffect:
  https://developer.android.com/topic/libraries/architecture/lifecycle
- The accelerometer reads about 9.8 m/s² from gravity even when the phone's lying still. Your shake
  test has to allow for it.
- Keep the sensor code in a small class of its own, outside the composables. The screen only starts
  and stops it.
- The random breed is picked in the ViewModel, so rotating keeps it. The dialog is an
  AlertDialog: https://developer.android.com/develop/ui/compose/components/dialog
- The important decision: how one long shake counts once. Say what threshold and pause you chose,
  and why, in your README.
- Testing: the emulator's Extended controls, Virtual sensors. A quick shake is hard with the
  sliders, and `adb emu sensor set acceleration` sends exact values. Done when:
- One shake shows one breed, not five
- Shaking does nothing while the list is loading or showing an error, or while the app's in the
  background
- Rotating with the dialog open keeps the same breed If you're stuck, reach out to me
