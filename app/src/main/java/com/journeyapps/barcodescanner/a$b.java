package com.journeyapps.barcodescanner;

import android.util.Log;
import android.view.SurfaceHolder;
import android.view.SurfaceHolder$Callback;
import defpackage.xi4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$b implements SurfaceHolder$Callback {
    public final /* synthetic */ a a;

    public a$b(a aVar) {
        this.a = aVar;
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder == null) {
            Log.e(a.c(), "*** WARNING *** surfaceChanged() gave us a null surface!");
        } else {
            a.a(this.a, new xi4(i2, i3));
            a.b(this.a);
        }
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        a.a(this.a, null);
    }

    @Override // android.view.SurfaceHolder$Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
    }
}
