package com.tencent.rtmp.video.a;

import android.media.projection.MediaProjection;
import com.tencent.rtmp.video.BaseBridge;
import com.tencent.rtmp.video.VirtualDisplayListener;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class l implements Runnable {
    private final f a;
    private final MediaProjection b;

    private l(f fVar, MediaProjection mediaProjection) {
        this.a = fVar;
        this.b = mediaProjection;
    }

    public static Runnable a(f fVar, MediaProjection mediaProjection) {
        return new l(fVar, mediaProjection);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.a;
        MediaProjection mediaProjection = this.b;
        fVar.f = false;
        if (mediaProjection != null) {
            BaseBridge.printLog("VirtualDisplayManager", "Got session ".concat(String.valueOf(mediaProjection)));
            fVar.e = mediaProjection;
            mediaProjection.registerCallback(fVar.i, fVar.b);
            fVar.b();
            f.b(fVar.e);
            fVar.c.a(fVar.h, 1000L);
            return;
        }
        HashMap map = new HashMap(fVar.d);
        fVar.d.clear();
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            VirtualDisplayListener virtualDisplayListener = ((f$a) it.next()).d;
            if (virtualDisplayListener != null) {
                virtualDisplayListener.onStartFinish(false, true);
            }
        }
        f.d();
    }
}
