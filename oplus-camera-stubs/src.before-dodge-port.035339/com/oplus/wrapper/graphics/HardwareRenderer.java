package com.oplus.wrapper.graphics;

public class HardwareRenderer {
    public HardwareRenderer() {}
    public static interface FrameDrawingCallback {
        default void onFrameDraw(long a0) { }
    }
}
