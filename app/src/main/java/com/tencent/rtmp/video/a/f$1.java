package com.tencent.rtmp.video.a;

import android.media.projection.MediaProjection$Callback;
import com.tencent.rtmp.video.BaseBridge;
import com.tencent.rtmp.video.VirtualDisplayListener;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class f$1 extends MediaProjection$Callback {
    final /* synthetic */ f a;

    public f$1(f fVar) {
        this.a = fVar;
    }

    public static /* synthetic */ void a(f fVar) {
        HashMap map = new HashMap(fVar.d);
        fVar.d.clear();
        for (f$a f_a : map.values()) {
            VirtualDisplayListener virtualDisplayListener = f_a.d;
            if (virtualDisplayListener != null) {
                if (f_a.e != null) {
                    virtualDisplayListener.onCaptureError();
                } else {
                    virtualDisplayListener.onStartFinish(false, false);
                }
            }
        }
        fVar.c();
    }

    @Override // android.media.projection.MediaProjection$Callback
    public final void onStop() {
        BaseBridge.printLog("VirtualDisplayManager", "MediaProjection session is no longer valid");
        f fVar = this.a;
        fVar.c.a(m.a(fVar));
    }
}
