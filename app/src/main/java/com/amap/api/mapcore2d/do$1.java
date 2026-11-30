package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class do$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ da b;
    final /* synthetic */ boolean c;
    final /* synthetic */ Cdo d;

    public do$1(Cdo cdo, Context context, da daVar, boolean z) {
        this.d = cdo;
        this.a = context;
        this.b = daVar;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            synchronized (Looper.getMainLooper()) {
                new dy(this.a, true).a(this.b);
            }
            if (this.c) {
                dp.a(Cdo.a(this.d));
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
