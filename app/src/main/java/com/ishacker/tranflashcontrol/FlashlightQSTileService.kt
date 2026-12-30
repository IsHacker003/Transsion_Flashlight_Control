package com.android.myapplication

import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.graphics.drawable.Icon

class FlashlightQSTileService : TileService() {

    // Called when the user adds your tile.
    override fun onTileAdded() {
        super.onTileAdded()
    }
    // Called when your app can update your tile.
    override fun onStartListening() {
        super.onStartListening()
    }

    // Called when your app can no longer update your tile.
    override fun onStopListening() {
        super.onStopListening()
    }

    // Called when the user taps on your tile in an active or inactive state.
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
    // Called when the user removes your tile.
    override fun onTileRemoved() {
        super.onTileRemoved()
    }

    fun openFlashLight(view: View) {
        val cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        val cameraId = cameraManager.cameraIdList[1]
        cameraManager.setTorchMode(cameraId, true)
    }
    fun closeFlashLight(view: View) {
        val cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        val cameraId = cameraManager.cameraIdList[1]
        cameraManager.setTorchMode(cameraId, false)
    }
}
