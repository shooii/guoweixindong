package com.amap.api.col.s;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dd$2 implements Callable<Void> {
    final /* synthetic */ dd a;

    public dd$2(dd ddVar) {
        this.a = ddVar;
    }

    private Void a() throws Exception {
        synchronized (this.a) {
            try {
                if (dd.a(this.a) == null) {
                    return null;
                }
                dd.b(this.a);
                if (dd.c(this.a)) {
                    dd.d(this.a);
                    dd.e(this.a);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Void call() throws Exception {
        return a();
    }
}
