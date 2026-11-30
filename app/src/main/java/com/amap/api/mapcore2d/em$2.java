package com.amap.api.mapcore2d;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class em$2 implements Callable<Void> {
    final /* synthetic */ em a;

    public em$2(em emVar) {
        this.a = emVar;
    }

    public Void a() throws Exception {
        synchronized (this.a) {
            try {
                if (em.a(this.a) == null) {
                    return null;
                }
                em.b(this.a);
                if (em.c(this.a)) {
                    em.d(this.a);
                    em.a(this.a, 0);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public /* synthetic */ Void call() throws Exception {
        return a();
    }
}
