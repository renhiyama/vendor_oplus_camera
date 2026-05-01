package com.pagani.camhalrestart;

import android.service.quicksettings.Tile;
import android.service.quicksettings.TileService;
import android.widget.Toast;

public class HalRestartTile extends TileService {

    @Override
    public void onStartListening() {
        super.onStartListening();
        Tile tile = getQsTile();
        if (tile != null) {
            tile.setLabel("Restart Cam HAL");
            tile.setState(Tile.STATE_ACTIVE);
            tile.updateTile();
        }
    }

    @Override
    public void onClick() {
        super.onClick();
        try {
            HalRestarter.restart();
            Toast.makeText(this, "Camera HAL restarted", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Restart failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
