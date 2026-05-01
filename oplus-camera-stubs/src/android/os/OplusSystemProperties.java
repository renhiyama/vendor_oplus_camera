// MANUAL-STUB: must proxy to android.os.SystemProperties — auto-stub returned
// null/0/false unconditionally, breaking OplusCamera's e6.p0.e() (which itself
// caught the empty-default fallback) and ultimately io.b.b() which fed null
// into vr.a$g.c(String) → NullPointerException at photo capture time
// (Struct.java:27, BaseMode.Sd:1759).
package android.os;

public class OplusSystemProperties {
    public OplusSystemProperties() {}
    public static String get(String key) {
        return android.os.SystemProperties.get(key);
    }
    public static String get(String key, String def) {
        return android.os.SystemProperties.get(key, def);
    }
    public static boolean getBoolean(String key, boolean def) {
        return android.os.SystemProperties.getBoolean(key, def);
    }
    public static int getInt(String key, int def) {
        return android.os.SystemProperties.getInt(key, def);
    }
    public static long getLong(String key, long def) {
        return android.os.SystemProperties.getLong(key, def);
    }
}
