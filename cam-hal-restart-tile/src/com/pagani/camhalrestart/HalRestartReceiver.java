package com.pagani.camhalrestart;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class HalRestartReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context ctx, Intent intent) {
        try {
            HalRestarter.restart();
            Toast.makeText(ctx, "Camera HAL restarted (broadcast)", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(ctx, "Restart failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
