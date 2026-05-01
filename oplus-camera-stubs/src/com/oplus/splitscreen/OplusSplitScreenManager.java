package com.oplus.splitscreen;

public class OplusSplitScreenManager {
    private static final com.oplus.splitscreen.OplusSplitScreenManager INSTANCE = new com.oplus.splitscreen.OplusSplitScreenManager();
    public OplusSplitScreenManager() {}
    public static com.oplus.splitscreen.OplusSplitScreenManager getInstance() { return INSTANCE; }
    public boolean unregisterSplitScreenObserver(com.oplus.app.IOplusSplitScreenObserver a0) { return false; }
}
