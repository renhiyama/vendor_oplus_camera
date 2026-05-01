package com.oplus.tblplayer;

public class IMediaPlayer {
    public IMediaPlayer() {}
    public void pause() { }
    public void prepareAsync() { }
    public void release() { }
    public void reset() { }
    public void setDataSource(android.net.Uri a0) { }
    public void setOnCompletionListener(com.oplus.tblplayer.IMediaPlayer.OnCompletionListener a0) { }
    public void setOnErrorListener(com.oplus.tblplayer.IMediaPlayer.OnErrorListener a0) { }
    public void setOnPreparedListener(com.oplus.tblplayer.IMediaPlayer.OnPreparedListener a0) { }
    public void setSurface(android.view.Surface a0) { }
    public void setVolume(float a0) { }
    public void start() { }
    public void stop() { }
    public static interface OnCompletionListener {
    }
    public static interface OnErrorListener {
    }
    public static interface OnPreparedListener {
    }
}
