package com.amap.api.mapcore2d;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fw {
    private static fw a;
    private ExecutorService b;
    private ConcurrentHashMap<fx, Future<?>> c = new ConcurrentHashMap<>();
    private fx$a d = new fw$1(this);

    private fw(int i) {
        try {
            this.b = new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(256));
        } catch (Throwable th) {
            Cdo.c(th, "TPool", "ThreadPool");
            th.printStackTrace();
        }
    }

    private synchronized void a(fx fxVar, boolean z) {
        try {
            Future<?> futureRemove = this.c.remove(fxVar);
            if (z && futureRemove != null) {
                futureRemove.cancel(true);
            }
        } catch (Throwable th) {
            Cdo.c(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }

    public static fw a(int i) {
        return new fw(i);
    }

    public static /* synthetic */ void a(fw fwVar, fx fxVar, boolean z) {
        fwVar.a(fxVar, z);
    }
}
