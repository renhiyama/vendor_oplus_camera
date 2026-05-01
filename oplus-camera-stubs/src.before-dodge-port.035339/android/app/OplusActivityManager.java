package android.app;

public class OplusActivityManager {
    public OplusActivityManager() {}
    public boolean addZoomWindowConfigChangedListener(com.oplus.app.IOplusZoomWindowConfigChangedListener a0) { return false; }
    public void adjustWindowFrameForZoom(android.view.WindowManager.LayoutParams a0, int a1, android.graphics.Rect a2, android.graphics.Rect a3) { }
    public java.util.List getAllTopAppInfos() { return null; }
    public java.lang.Object getCurrentZoomWindowState() { return null; }
    public java.util.List getZoomAppConfigList(int a0) { return null; }
    public android.graphics.Rect getZoomBounds(boolean a0, int a1) { return null; }
    public android.graphics.Rect getZoomBoundsByTaskId(int a0, int a1) { return null; }
    public java.lang.Object getZoomWindowConfig() { return null; }
    public boolean handleShowCompatibilityToast(java.lang.String a0, int a1, java.lang.String a2, android.os.Bundle a3, int a4) { return false; }
    public void hideZoomWindow(int a0) { }
    public boolean isSupportZoomMode(java.lang.String a0, int a1, java.lang.String a2, android.os.Bundle a3) { return false; }
    public boolean isSupportZoomWindowMode() { return false; }
    public boolean isZoomSimpleModeEnable() { return false; }
    public boolean isZoomSupportMultiWindow(java.lang.String a0, android.content.ComponentName a1) { return false; }
    public void notifyZoomStateChange(java.lang.String a0, int a1) { }
    public void onControlViewChanged(java.lang.Object a0) { }
    public void onFloatHandleViewChanged(java.lang.Object a0) { }
    public void onInputEvent(java.lang.Object a0) { }
    public boolean registerZoomAppObserver(java.lang.Object a0) { return false; }
    public boolean registerZoomStateListener(java.lang.Object a0) { return false; }
    public boolean registerZoomWindowObserver(java.lang.Object a0) { return false; }
    public boolean removeZoomWindowConfigChangedListener(com.oplus.app.IOplusZoomWindowConfigChangedListener a0) { return false; }
    public boolean requestDeviceFolded(int a0, boolean a1) { return false; }
    public void setZoomWindowConfig(java.lang.Object a0) { }
    public void startActivity(android.content.Intent a0) { }
    public void startMiniZoomFromZoom(int a0) { }
    public int startZoomWindow(android.content.Intent a0, android.os.Bundle a1, int a2, java.lang.String a3) { return 0; }
    public int startZoomWindowByPendingIntent(android.app.PendingIntent a0, android.os.Bundle a1, int a2, java.lang.String a3) { return 0; }
    public boolean unregisterZoomAppObserver(java.lang.Object a0) { return false; }
    public boolean unregisterZoomStateListener(java.lang.Object a0) { return false; }
    public boolean unregisterZoomWindowObserver(java.lang.Object a0) { return false; }
}
