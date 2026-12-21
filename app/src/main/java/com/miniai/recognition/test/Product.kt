package com.miniai.recognition.test

/**
 * Which features this app ships. The home screen, Settings and the manifest follow these flags.
 * Each product build sets them differently.
 */
object Product {
    /** Enrolled People + Face Recognition, and the match score in Settings. */
    const val RECOGNITION = false

    /** Live-camera Liveness Detection, and liveness score / frames per check in Settings. */
    const val LIVENESS = true

    /** Face Attributes. */
    const val ATTRIBUTES = false
}
