package com.oplus.osense;

public class OsenseResEventClient {
    private static final com.oplus.osense.OsenseResEventClient INSTANCE = new com.oplus.osense.OsenseResEventClient();
    public OsenseResEventClient() {}
    public static com.oplus.osense.OsenseResEventClient getInstance() { return INSTANCE; }
    public int registerEventCallback(com.oplus.osense.eventinfo.OsenseEventCallback a0, com.oplus.osense.eventinfo.EventConfig a1) { return 0; }
    public void requestSceneAction(android.os.Bundle a0) { }
    public void startBackgroundRunning(android.content.Context a0, int a1, com.oplus.osense.task.BgRunningCallback a2) { }
    public boolean stopBackgroundRunning(android.content.Context a0, int a1) { return false; }
    public int unregisterEventCallback(com.oplus.osense.eventinfo.OsenseEventCallback a0) { return 0; }
}
