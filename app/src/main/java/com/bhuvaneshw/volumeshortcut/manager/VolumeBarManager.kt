package com.bhuvaneshw.volumeshortcut.manager

import android.accessibilityservice.AccessibilityService
import android.content.Context
import android.media.AudioManager

class VolumeBarManager(context: Context) {

    private val audioManager =
        context.getSystemService(AccessibilityService.AUDIO_SERVICE) as AudioManager

    fun showVolumeBar() {
        audioManager.adjustVolume(AudioManager.ADJUST_SAME, AudioManager.FLAG_SHOW_UI)
    }

}


