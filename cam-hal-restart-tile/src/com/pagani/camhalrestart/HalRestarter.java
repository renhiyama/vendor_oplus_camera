package com.pagani.camhalrestart;

import java.io.DataOutputStream;
import java.io.IOException;

public final class HalRestarter {

    private HalRestarter() {}

    /**
     * Shells out to Magisk's `su` and asks init to restart the camera HAL
     * provider and AOSP cameraserver. Required because, after a missing-OEM-AI
     * crash, both end up in a corrupt state and a fresh camera open would
     * inherit the zombie session — visible as a black preview.
     */
    public static void restart() throws IOException, InterruptedException {
        Process p = Runtime.getRuntime().exec(new String[]{"su"});
        DataOutputStream os = new DataOutputStream(p.getOutputStream());
        // Kill OplusCamera so it can't hold stale HAL session refs.
        os.writeBytes("am force-stop com.oplus.camera\n");
        // Restart camera HAL service (Qualcomm provider) — wipes OEM AI state.
        os.writeBytes("setprop ctl.restart vendor.camera-provider\n");
        // Restart AOSP cameraserver — drops stale device handles + vendor tags.
        os.writeBytes("setprop ctl.restart cameraserver\n");
        // Wait briefly for them to come back, then bring camera UI up clean.
        os.writeBytes("sleep 2\n");
        os.writeBytes("am start -n com.oplus.camera/.Camera\n");
        os.writeBytes("exit\n");
        os.flush();
        os.close();
        int rc = p.waitFor();
        if (rc != 0) {
            throw new IOException("su exited with " + rc);
        }
    }
}
