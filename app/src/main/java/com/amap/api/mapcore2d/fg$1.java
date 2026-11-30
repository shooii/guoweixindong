package com.amap.api.mapcore2d;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fg$1 implements Runnable {
    final /* synthetic */ Context a;
    final /* synthetic */ ff b;

    public fg$1(Context context, ff ffVar) {
        this.a = context;
        this.b = ffVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            synchronized (fg.class) {
                fg.a(this.a, this.b.a());
            }
        } catch (Throwable th) {
            Cdo.c(th, "stm", "as");
        }
    }
}
