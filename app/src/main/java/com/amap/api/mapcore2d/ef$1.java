package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ef$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ String b;

    public ef$1(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            eb.a(new dt(this.a, ed.c()), this.a, this.b);
        } catch (Throwable th) {
            eh.a(th, "InstanceFactory", "rollBack");
        }
    }
}
