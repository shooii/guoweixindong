package com.amap.api.col.s;

import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ek extends em {
    private static ek c = new ek(new ej$a().a("amap-global-threadPool").a());

    private ek(ej ejVar) {
        try {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(ejVar.a(), ejVar.b(), ejVar.d(), TimeUnit.SECONDS, ejVar.c(), ejVar);
            this.a = threadPoolExecutor;
            threadPoolExecutor.allowCoreThreadTimeOut(true);
        } catch (Throwable th) {
            cs.c(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    public static ek a() {
        return c;
    }
}
