package com.oplus.wrapper.app;

public interface IApplicationThread extends android.os.IInterface {
    public static abstract class Stub extends android.os.Binder implements com.oplus.wrapper.app.IApplicationThread {
        public Stub() {}
        @Override public android.os.IBinder asBinder() { return this; }
    }
}
