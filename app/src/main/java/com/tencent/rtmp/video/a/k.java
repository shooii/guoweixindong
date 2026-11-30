package com.tencent.rtmp.video.a;

import android.media.projection.MediaProjection;
import android.view.Surface;
import com.tencent.rtmp.video.BaseBridge;
import com.tencent.rtmp.video.VirtualDisplayListener;
import com.tencent.rtmp.video.VirtualDisplayWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class k implements Runnable {
    private final f a;
    private final Surface b;
    private final int c;
    private final int d;
    private final VirtualDisplayListener e;

    private k(f fVar, Surface surface, int i, int i2, VirtualDisplayListener virtualDisplayListener) {
        this.a = fVar;
        this.b = surface;
        this.c = i;
        this.d = i2;
        this.e = virtualDisplayListener;
    }

    public static Runnable a(f fVar, Surface surface, int i, int i2, VirtualDisplayListener virtualDisplayListener) {
        return new k(fVar, surface, i, i2, virtualDisplayListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.a;
        Surface surface = this.b;
        int i = this.c;
        int i2 = this.d;
        VirtualDisplayListener virtualDisplayListener = this.e;
        if (surface == null) {
            BaseBridge.printLog("VirtualDisplayManager", "Invalid surface is null.");
            virtualDisplayListener.onStartFinish(false, false);
            return;
        }
        f$a f_a = fVar.d.get(surface);
        if (f_a != null) {
            VirtualDisplayWrapper virtualDisplayWrapper = f_a.e;
            if (virtualDisplayWrapper != null) {
                virtualDisplayWrapper.release();
                BaseBridge.printLog("VirtualDisplayManager", "VirtualDisplay released, " + f_a.e);
            }
            f_a.b = i;
            f_a.c = i2;
            f_a.d = virtualDisplayListener;
        } else {
            f_a = new f$a((byte) 0);
            f_a.a = surface;
            f_a.b = i;
            f_a.c = i2;
            f_a.d = virtualDisplayListener;
            f_a.e = null;
            fVar.d.put(surface, f_a);
        }
        MediaProjection mediaProjection = fVar.e;
        if (mediaProjection == null) {
            BaseBridge.printLog("VirtualDisplayManager", "Invalid mediaProjection is null.");
            return;
        }
        try {
            f_a.e = new VirtualDisplayWrapper(mediaProjection.createVirtualDisplay("TXCScreenCapture", f_a.b, f_a.c, 1, 1, f_a.a, null, null));
            BaseBridge.printLog("VirtualDisplayManager", "update VirtualDisplay success" + f_a.e);
            VirtualDisplayListener virtualDisplayListener2 = f_a.d;
            if (virtualDisplayListener2 != null) {
                virtualDisplayListener2.onVirtualDisplayCreate(f_a.e);
            }
        } catch (Throwable th) {
            BaseBridge.printLog("VirtualDisplayManager", "update VirtualDisplay error ".concat(String.valueOf(th)));
        }
    }
}
