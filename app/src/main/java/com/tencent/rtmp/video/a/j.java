package com.tencent.rtmp.video.a;

import android.view.Surface;
import com.tencent.rtmp.video.BaseBridge;
import com.tencent.rtmp.video.VirtualDisplayWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class j implements Runnable {
    private final f a;
    private final Surface b;

    private j(f fVar, Surface surface) {
        this.a = fVar;
        this.b = surface;
    }

    public static Runnable a(f fVar, Surface surface) {
        return new j(fVar, surface);
    }

    @Override // java.lang.Runnable
    public final void run() {
        VirtualDisplayWrapper virtualDisplayWrapper;
        f fVar = this.a;
        Surface surface = this.b;
        if (surface != null) {
            f$a f_aRemove = fVar.d.remove(surface);
            if (f_aRemove != null && (virtualDisplayWrapper = f_aRemove.e) != null) {
                virtualDisplayWrapper.release();
                BaseBridge.printLog("VirtualDisplayManager", "VirtualDisplay released, " + f_aRemove.e);
            }
            fVar.c();
        }
    }
}
