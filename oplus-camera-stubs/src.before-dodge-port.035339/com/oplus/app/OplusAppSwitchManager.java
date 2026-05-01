package com.oplus.app;

public class OplusAppSwitchManager {
    private static final com.oplus.app.OplusAppSwitchManager INSTANCE = new com.oplus.app.OplusAppSwitchManager();
    public OplusAppSwitchManager() {}
    public static com.oplus.app.OplusAppSwitchManager getInstance() { return INSTANCE; }
    public boolean registerAppSwitchObserver(android.content.Context a0, com.oplus.app.OplusAppSwitchManager.OnAppSwitchObserver a1, com.oplus.app.OplusAppSwitchConfig a2) { return false; }
    public boolean unregisterAppSwitchObserver(android.content.Context a0, com.oplus.app.OplusAppSwitchManager.OnAppSwitchObserver a1) { return false; }
    public static interface OnAppSwitchObserver {
    }
}
