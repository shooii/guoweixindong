package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ek$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;
    final /* synthetic */ ek d;

    public ek$1(ek ekVar, Context context, String str, String str2) {
        this.d = ekVar;
        this.a = context;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.d.a(this.a, this.b, this.c);
        } catch (Throwable th) {
            eh.a(th, "dLoader", "run()");
        }
    }
}
