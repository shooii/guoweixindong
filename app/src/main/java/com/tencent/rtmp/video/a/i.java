package com.tencent.rtmp.video.a;

import android.media.projection.MediaProjection;
import android.view.Surface;
import com.tencent.rtmp.video.BaseBridge;
import com.tencent.rtmp.video.VirtualDisplayListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class i implements Runnable {
    private final f a;
    private final Surface b;
    private final int c;
    private final int d;
    private final MediaProjection e;
    private final VirtualDisplayListener f;

    private i(f fVar, Surface surface, int i, int i2, MediaProjection mediaProjection, VirtualDisplayListener virtualDisplayListener) {
        this.a = fVar;
        this.b = surface;
        this.c = i;
        this.d = i2;
        this.e = mediaProjection;
        this.f = virtualDisplayListener;
    }

    public static Runnable a(f fVar, Surface surface, int i, int i2, MediaProjection mediaProjection, VirtualDisplayListener virtualDisplayListener) {
        return new i(fVar, surface, i, i2, mediaProjection, virtualDisplayListener);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.a;
        Surface surface = this.b;
        int i = this.c;
        int i2 = this.d;
        MediaProjection mediaProjection = this.e;
        VirtualDisplayListener virtualDisplayListener = this.f;
        if (surface == null) {
            BaseBridge.printLog("VirtualDisplayManager", "surface is null!");
            virtualDisplayListener.onStartFinish(false, false);
            return;
        }
        f$a f_a = new f$a((byte) 0);
        f_a.a = surface;
        f_a.b = i;
        f_a.c = i2;
        f_a.d = virtualDisplayListener;
        f_a.e = null;
        fVar.d.put(surface, f_a);
        fVar.c.c(fVar.h);
        MediaProjection mediaProjection2 = fVar.e;
        if (mediaProjection2 == null && mediaProjection == null) {
            if (fVar.f) {
                fVar.c.c(fVar.g);
                fVar.c.a(fVar.g, 1000L);
                return;
            } else {
                fVar.f = true;
                f.a();
                return;
            }
        }
        if (mediaProjection == null || mediaProjection2 == mediaProjection) {
            fVar.b();
        } else {
            BaseBridge.printLog("VirtualDisplayManager", "start capture with media projection from user:".concat(String.valueOf(mediaProjection)));
            fVar.a(mediaProjection);
        }
    }
}
