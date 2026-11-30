package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fe$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ fd b;

    public fe$1(Context context, fd fdVar) {
        this.a = context;
        this.b = fdVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            synchronized (fe.class) {
                try {
                    String string = Long.toString(System.currentTimeMillis());
                    fa faVarA = fh.a(fe.a());
                    fh.a(this.a, faVarA, dm.i, fe.a, 2097152, "6");
                    if (faVarA.e == null) {
                        faVarA.e = new de(new dg(new di(new dg())));
                    }
                    fb.a(string, this.b.a(), faVarA);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            Cdo.c(th2, "ofm", "aple");
        }
    }
}
