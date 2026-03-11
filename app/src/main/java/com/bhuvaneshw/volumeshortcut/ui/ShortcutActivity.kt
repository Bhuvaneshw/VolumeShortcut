package com.bhuvaneshw.volumeshortcut.ui

import android.app.Activity
import android.os.Bundle
import com.bhuvaneshw.volumeshortcut.manager.VolumeBarManager

class ShortcutActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        VolumeBarManager(this).showVolumeBar()
        finish()
    }
}
