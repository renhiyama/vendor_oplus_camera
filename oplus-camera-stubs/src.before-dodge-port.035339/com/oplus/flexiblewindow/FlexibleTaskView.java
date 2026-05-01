// MANUAL-STUB: must extend android.view.View — verifier rejects otherwise.
package com.oplus.flexiblewindow;

public class FlexibleTaskView extends android.view.View {
    public FlexibleTaskView(android.content.Context a0) { super(a0); }
    public void release() {}
    public void resize(android.graphics.Rect a0) {}
    public void setListener(java.util.concurrent.Executor a0, Listener a1) {}
    public interface Listener {
        default void onInitialized(boolean a0) {}
        default void onTaskChanged(int a0, android.content.ComponentName a1, android.graphics.Rect a2) {}
    }
}
