package com.ishacker.tranflashcontrol

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.graphics.drawable.Icon
import android.content.Context
import android.hardware.camera2.CameraManager

class FlashlightQSTileService : TileService() {


    override fun onTileAdded() {
        super.onTileAdded()
    }

    override fun onStartListening() {
        super.onStartListening()
    }


    override fun onStopListening() {
        super.onStopListening()
    }


    override fun onClick() {
        super.onClick()
        qsTile.state = if (qsTile.state == Tile.STATE_ACTIVE) Tile.STATE_INACTIVE else Tile.STATE_ACTIVE
        qsTile.contentDescription = if (qsTile.state == Tile.STATE_ACTIVE) "On" else "Off"
        qsTile.icon = if (qsTile.state == Tile.STATE_ACTIVE) Icon.createWithResource(this,R.drawable.f_flashlight_on) else Icon.createWithResource(this,R.drawable.f_flashlight_off)
        if (qsTile.state == Tile.STATE_ACTIVE) {
            openFlashLight()
        }
        else {
            closeFlashLight()
        }
        qsTile.updateTile()
    }

    override fun onTileRemoved() {
        super.onTileRemoved()
    }

    fun openFlashLight() {
        val cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        val cameraId = cameraManager.cameraIdList[1]
        cameraManager.setTorchMode(cameraId, true)
    }
    fun closeFlashLight() {
        val cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        val cameraId = cameraManager.cameraIdList[1]
        cameraManager.setTorchMode(cameraId, false)
    }
}
