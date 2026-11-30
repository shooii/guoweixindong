package com.amap.api.mapcore2d;

import android.content.Context;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dm$1 implements Runnable {
    final /* synthetic */ Context a;

    public dm$1(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            fc.a(this.a);
            dp.b(this.a);
            dp.d(this.a);
            dp.c(this.a);
            fg.a(this.a);
            fe.a(this.a);
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            Cdo.c(th, "Lg", "proL");
        }
    }
}
