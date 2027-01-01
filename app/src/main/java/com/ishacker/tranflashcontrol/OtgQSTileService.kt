package com.ishacker.tranflashcontrol

import android.graphics.drawable.Icon
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import com.ishacker.tranflashcontrol.Commons.ToggleOTG
import com.ishacker.tranflashcontrol.Commons.getSystemProperty
import com.ishacker.tranflashcontrol.Commons.hasRootAccess

class OtgQSTileService : TileService() {


    override fun onTileAdded() {
        super.onTileAdded()
        if (hasRootAccess()) {
            qsTile.state =
                if (getSystemProperty("persist.sys.tran.otg.preference") == "1") Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            qsTile.icon = if (qsTile.state == Tile.STATE_ACTIVE) Icon.createWithResource(
                this,
                R.drawable.otg_on
            ) else Icon.createWithResource(this, R.drawable.otg_off)
            qsTile.updateTile()
        }
        else {
            qsTile.state = Tile.STATE_UNAVAILABLE
            qsTile.stateDescription = "Root needed"
            qsTile.updateTile()
        }
    }

    override fun onStartListening() {
        super.onStartListening()
        if (!(hasRootAccess())) {
            qsTile.state = Tile.STATE_UNAVAILABLE
            qsTile.stateDescription = "Root needed"
            qsTile.updateTile()
        }
        else {
            qsTile.state =
                if (getSystemProperty("persist.sys.tran.otg.preference") == "1") Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            qsTile.icon = if (qsTile.state == Tile.STATE_ACTIVE) Icon.createWithResource(
                this,
                R.drawable.otg_on
            ) else Icon.createWithResource(this, R.drawable.otg_off)
            qsTile.updateTile()
        }
    }


    override fun onStopListening() {
        super.onStopListening()
    }


    override fun onClick() {
        super.onClick()
        if (qsTile.state != Tile.STATE_UNAVAILABLE) {
            qsTile.state =
                if (qsTile.state == Tile.STATE_ACTIVE) Tile.STATE_INACTIVE else Tile.STATE_ACTIVE
            if (qsTile.state == Tile.STATE_ACTIVE) {
                ToggleOTG(1)
            } else {
                ToggleOTG(0)
            }
            qsTile.icon = if (qsTile.state == Tile.STATE_ACTIVE) Icon.createWithResource(
                this,
                R.drawable.otg_on
            ) else Icon.createWithResource(this, R.drawable.otg_off)
            qsTile.updateTile()
        }
    }

    override fun onTileRemoved() {
        super.onTileRemoved()
    }
}
