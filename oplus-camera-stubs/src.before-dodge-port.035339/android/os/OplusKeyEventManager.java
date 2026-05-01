package android.os;

public class OplusKeyEventManager {
    private static final android.os.OplusKeyEventManager INSTANCE = new android.os.OplusKeyEventManager();
    public OplusKeyEventManager() {}
    public static android.os.OplusKeyEventManager getInstance() { return INSTANCE; }
    public boolean registerKeyEventInterceptor(android.content.Context a0, java.lang.String a1, android.os.OplusKeyEventManager.OnKeyEventObserver a2, android.util.ArrayMap a3) { return false; }
    public boolean registerKeyEventObserver(android.content.Context a0, android.os.OplusKeyEventManager.OnKeyEventObserver a1, int a2) { return false; }
    public boolean unregisterKeyEventInterceptor(android.content.Context a0, java.lang.String a1, android.os.OplusKeyEventManager.OnKeyEventObserver a2) { return false; }
    public boolean unregisterKeyEventObserver(android.content.Context a0, android.os.OplusKeyEventManager.OnKeyEventObserver a1) { return false; }
    public static interface OnKeyEventObserver {
    }
}
