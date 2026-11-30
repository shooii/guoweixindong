package com.tencent.liteav.videobase.utils;

import android.graphics.SurfaceTexture;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class f implements Runnable {
    private final SurfaceTextureHolder a;
    private final SurfaceTexture b;

    private f(SurfaceTextureHolder surfaceTextureHolder, SurfaceTexture surfaceTexture) {
        this.a = surfaceTextureHolder;
        this.b = surfaceTexture;
    }

    public static Runnable a(SurfaceTextureHolder surfaceTextureHolder, SurfaceTexture surfaceTexture) {
        return new f(surfaceTextureHolder, surfaceTexture);
    }

    @Override // java.lang.Runnable
    public final void run() {
        SurfaceTextureHolder.lambda$onFrameAvailable$0(this.a, this.b);
    }
}
