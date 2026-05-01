package android.app;

public class OplusActivityTaskManager {
    private static final android.app.OplusActivityTaskManager INSTANCE = new android.app.OplusActivityTaskManager();
    public OplusActivityTaskManager() {}
    public static android.app.OplusActivityTaskManager getInstance() { return INSTANCE; }
    public android.content.ComponentName getTopActivityComponentName() { return null; }
    public java.util.List getVisibleTasks(int a0) { return null; }
    public java.lang.Object getZoomTaskController() { return null; }
    public boolean registerTaskInfoChangeListener(java.lang.Object a0, int a1, int a2) { return false; }
    public boolean unregisterTaskInfoChangeListener(java.lang.Object a0) { return false; }
}
