package com.tencent.liteav.videoproducer2.capture;

import android.media.projection.MediaProjection;
import android.view.Surface;
import com.tencent.rtmp.video.BaseBridge;
import com.tencent.rtmp.video.BaseBridge$BaseBridgeCallback;
import com.tencent.rtmp.video.VirtualDisplayListener;
import com.tencent.rtmp.video.VirtualDisplayWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class j {
    private static BaseBridge$BaseBridgeCallback g;
    Surface a;
    MediaProjection b;
    int c;
    int d;
    VirtualDisplayWrapper e;
    VirtualDisplayListener f = new j$1(this);
    private NativeScreenCaptureListener h;

    static {
        a aVar = new a();
        g = aVar;
        BaseBridge.setBaseBridgeCallback(aVar);
    }

    public j(Surface surface, int i, int i2, MediaProjection mediaProjection, NativeScreenCaptureListener nativeScreenCaptureListener) {
        this.a = surface;
        this.b = mediaProjection;
        this.h = nativeScreenCaptureListener;
        this.c = i;
        this.d = i2;
    }

    public static /* synthetic */ NativeScreenCaptureListener a(j jVar) {
        return jVar.h;
    }

    public static /* synthetic */ VirtualDisplayWrapper a(j jVar, VirtualDisplayWrapper virtualDisplayWrapper) {
        jVar.e = virtualDisplayWrapper;
        return virtualDisplayWrapper;
    }
}
