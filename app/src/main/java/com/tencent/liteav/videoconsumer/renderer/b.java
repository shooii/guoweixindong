package com.tencent.liteav.videoconsumer.renderer;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class b implements Runnable {
    private final a a;
    private final Surface b;

    private b(a aVar, Surface surface) {
        this.a = aVar;
        this.b = surface;
    }

    public static Runnable a(a aVar, Surface surface) {
        return new b(aVar, surface);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a.a(this.a, this.b);
    }
}
