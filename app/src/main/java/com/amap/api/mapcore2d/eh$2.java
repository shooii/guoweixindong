package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eh$2 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ da b;

    public eh$2(Context context, da daVar) {
        this.a = context;
        this.b = daVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            eb.a(this.a, this.b);
        } catch (Throwable unused) {
        }
    }
}
