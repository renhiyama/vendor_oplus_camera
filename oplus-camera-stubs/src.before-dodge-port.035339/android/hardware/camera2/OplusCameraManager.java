package android.hardware.camera2;

public class OplusCameraManager {
    private static final android.hardware.camera2.OplusCameraManager INSTANCE = new android.hardware.camera2.OplusCameraManager();
    public OplusCameraManager() {}
    public static android.hardware.camera2.TotalCaptureResult generateTotalCaptureResult(java.lang.Object a0, long a1) { return null; }
    public static java.lang.Object getEmptyCameraMetadataNative(long[] a0) { return null; }
    public static android.hardware.camera2.OplusCameraManager getInstance() { return INSTANCE; }
    public static int getMetadataTag(android.hardware.camera2.CaptureResult.Key a0) { return 0; }
    public boolean isAuthedClient(android.content.Context a0) { return false; }
    public static java.lang.Object metaDataValueConvert(android.hardware.camera2.CaptureResult.Key a0, int a1, byte[] a2) { return null; }
    public void preOpenCamera(android.content.Context a0) { }
    public void sendOplusExtCamCmd(android.content.Context a0, android.hardware.camera2.IOplusCameraManager.Cmd a1, int[] a2) { }
    public void setCallInfo() { }
    public void setDeathRecipient(android.os.IBinder a0) { }
}
