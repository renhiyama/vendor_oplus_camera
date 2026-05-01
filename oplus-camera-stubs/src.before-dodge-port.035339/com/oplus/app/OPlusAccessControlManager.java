package com.oplus.app;

public class OPlusAccessControlManager {
    private static final com.oplus.app.OPlusAccessControlManager INSTANCE = new com.oplus.app.OPlusAccessControlManager();
    public static int USER_CURRENT = 0;
    public OPlusAccessControlManager() {}
    public static com.oplus.app.OPlusAccessControlManager getInstance() { return INSTANCE; }
    public boolean isEncryptPass(java.lang.String a0, int a1) { return false; }
    public boolean isEncryptedPackage(java.lang.String a0, int a1) { return false; }
}
