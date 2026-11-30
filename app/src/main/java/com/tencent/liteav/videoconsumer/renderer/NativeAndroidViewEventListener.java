package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.rtmp.ui.AndroidViewEventListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class NativeAndroidViewEventListener implements AndroidViewEventListener {
    private long mNativeHandler;

    public NativeAndroidViewEventListener(long j) {
        this.mNativeHandler = j;
    }

    private static native void nativeOnTap(long j, int i, int i2, int i3, int i4);

    private static native void nativeOnZoom(long j, float f);

    private static native void nativeonSizeChanged(long j, int i, int i2, int i3, int i4);

    @Override // com.tencent.rtmp.ui.AndroidViewEventListener
    public synchronized void onSizeChanged(int i, int i2, int i3, int i4) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeonSizeChanged(j, i, i2, i3, i4);
        }
    }

    @Override // com.tencent.rtmp.ui.AndroidViewEventListener
    public synchronized void onTap(int i, int i2, int i3, int i4) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnTap(j, i, i2, i3, i4);
        }
    }

    @Override // com.tencent.rtmp.ui.AndroidViewEventListener
    public synchronized void onZoom(float f) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnZoom(j, f);
        }
    }

    public synchronized void resetNativeHandle() {
        this.mNativeHandler = 0L;
    }
}
