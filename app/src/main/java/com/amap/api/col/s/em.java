package com.amap.api.col.s;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class em {
    protected ThreadPoolExecutor a;
    private ConcurrentHashMap<el, Future<?>> c = new ConcurrentHashMap<>();
    protected el$a b = new em$1(this);

    private synchronized void a(el elVar, Future<?> future) {
        try {
            this.c.put(elVar, future);
        } catch (Throwable th) {
            cs.c(th, "TPool", "addQueue");
            th.printStackTrace();
        }
    }

    private synchronized boolean c(el elVar) {
        boolean zContainsKey;
        try {
            zContainsKey = this.c.containsKey(elVar);
        } catch (Throwable th) {
            cs.c(th, "TPool", "contain");
            th.printStackTrace();
            zContainsKey = false;
        }
        return zContainsKey;
    }

    public final void b(el elVar) {
        ThreadPoolExecutor threadPoolExecutor;
        if (c(elVar) || (threadPoolExecutor = this.a) == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        elVar.e = this.b;
        try {
            Future<?> futureSubmit = this.a.submit(elVar);
            if (futureSubmit == null) {
                return;
            }
            a(elVar, futureSubmit);
        } catch (RejectedExecutionException e) {
            cs.c(e, "TPool", "addTask");
        }
    }

    public final synchronized void a(el elVar) {
        try {
            this.c.remove(elVar);
        } catch (Throwable th) {
            cs.c(th, "TPool", "removeQueue");
            th.printStackTrace();
        }
    }
}
