package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder$Callback;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$1 implements SurfaceHolder$Callback {
    final /* synthetic */ e a;

    public e$1(e eVar) {
        this.a = eVar;
    }

    @Override // android.view.SurfaceHolder$Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder != null) {
            LiteavLog.i(e.d(this.a), "surfaceChanged,format=%d,Size(%dx%d)", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
            e.a(this.a, surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder$Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        if (surfaceHolder != null) {
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            LiteavLog.i(e.d(this.a), "surfaceCreated,Size(%dx%d)", Integer.valueOf(surfaceFrame.width()), Integer.valueOf(surfaceFrame.height()));
            e.a(this.a, surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder$Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        LiteavLog.i(e.d(this.a), "surfaceDestroyed");
        e.e(this.a);
    }
}
