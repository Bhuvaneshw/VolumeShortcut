package com.bhuvaneshw.volumeshortcut.service

import android.service.quicksettings.TileService
import com.bhuvaneshw.volumeshortcut.manager.VolumeBarManager

class VolumeBarQSTService : TileService() {

    private lateinit var volumeBarManager: VolumeBarManager

    override fun onCreate() {
        super.onCreate()
        volumeBarManager = VolumeBarManager(this)
    }

    override fun onClick() {
        volumeBarManager.showVolumeBar()
    }

}
