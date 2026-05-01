// MANUAL-STUB: needed for IPU SDK classloader (it can't see classes31).
package com.oplus.wrapper.os;

public class SystemProperties {
    public SystemProperties() {}
    public static String get(String key) { return android.os.SystemProperties.get(key); }
    public static String get(String key, String def) { return android.os.SystemProperties.get(key, def); }
    public static int getInt(String key, int def) { return android.os.SystemProperties.getInt(key, def); }
    public static long getLong(String key, long def) { return android.os.SystemProperties.getLong(key, def); }
    public static boolean getBoolean(String key, boolean def) { return android.os.SystemProperties.getBoolean(key, def); }
    public static void set(String key, String value) { android.os.SystemProperties.set(key, value); }
    public static void getPropertiesCalledStats(String tag) {}
}
