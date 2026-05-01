// MANUAL-STUB: returns real storage paths instead of null so OplusCamera's
// Storage.q() doesn't NPE when calling File.toString() on the result.
package com.oplus.os;

public class OplusUsbEnvironment {
    public OplusUsbEnvironment() {}
    public static java.io.File getInternalSdDirectory(android.content.Context ctx) {
        return android.os.Environment.getExternalStorageDirectory();
    }
    public static java.io.File getExternalSdDirectory(android.content.Context ctx) {
        return null; // no external SD on most devices
    }
    public static String getInternalSdState(android.content.Context ctx) {
        return android.os.Environment.MEDIA_MOUNTED;
    }
    public static String getExternalSdState(android.content.Context ctx) {
        return android.os.Environment.MEDIA_UNMOUNTED;
    }
    public static boolean isVolumeMounted(android.content.Context ctx, String path) {
        return path != null && new java.io.File(path).exists();
    }
}
