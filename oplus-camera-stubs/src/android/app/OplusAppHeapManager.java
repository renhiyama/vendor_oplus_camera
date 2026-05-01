package android.app;

public class OplusAppHeapManager {
    private static final android.app.OplusAppHeapManager INSTANCE = new android.app.OplusAppHeapManager();
    public OplusAppHeapManager() {}
    public static android.app.OplusAppHeapManager getInstance() { return INSTANCE; }
}
