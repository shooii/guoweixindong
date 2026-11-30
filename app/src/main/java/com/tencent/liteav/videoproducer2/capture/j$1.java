package com.tencent.liteav.videoproducer2.capture;

import com.tencent.rtmp.video.VirtualDisplayListener;
import com.tencent.rtmp.video.VirtualDisplayWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class j$1 implements VirtualDisplayListener {
    final /* synthetic */ j a;

    public j$1(j jVar) {
        this.a = jVar;
    }

    @Override // com.tencent.rtmp.video.VirtualDisplayListener
    public final void onCaptureError() {
        if (j.a(this.a) != null) {
            j.a(this.a).onCaptureError();
        }
    }

    @Override // com.tencent.rtmp.video.VirtualDisplayListener
    public final void onStartFinish(boolean z, boolean z2) {
        if (j.a(this.a) != null) {
            j.a(this.a).onStartFinish(z, z2);
        }
    }

    @Override // com.tencent.rtmp.video.VirtualDisplayListener
    public final void onVirtualDisplayCreate(VirtualDisplayWrapper virtualDisplayWrapper) {
        j.a(this.a, virtualDisplayWrapper);
    }
}
