package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eg {
    private static final eg a = new eg();
    private static final ThreadFactory d = new eg$b();
    private final Map<String, ei> b = new HashMap();
    private final Map<String, eg$a> c = new HashMap();
    private ExecutorService e = null;

    private eg() {
    }

    private boolean b(da daVar) {
        return (daVar == null || TextUtils.isEmpty(daVar.b()) || TextUtils.isEmpty(daVar.a())) ? false : true;
    }

    public ei a(Context context, da daVar) throws Exception {
        ei eiVar;
        if (!b(daVar) || context == null) {
            return null;
        }
        String strA = daVar.a();
        synchronized (this.b) {
            eiVar = this.b.get(strA);
            if (eiVar == null) {
                try {
                    ek ekVar = new ek(context.getApplicationContext(), daVar, true);
                    try {
                        this.b.put(strA, ekVar);
                        ec.a(context, daVar);
                    } catch (Throwable unused) {
                    }
                    eiVar = ekVar;
                } catch (Throwable unused2) {
                }
            }
        }
        return eiVar;
    }

    public static eg b() {
        return a;
    }

    public eg$a a(da daVar) {
        synchronized (this.c) {
            try {
                if (!b(daVar)) {
                    return null;
                }
                String strA = daVar.a();
                eg$a eg_a = this.c.get(strA);
                if (eg_a == null) {
                    try {
                        eg$a eg_a2 = new eg$a(this);
                        try {
                            this.c.put(strA, eg_a2);
                        } catch (Throwable unused) {
                        }
                        eg_a = eg_a2;
                    } catch (Throwable unused2) {
                    }
                }
                return eg_a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public ExecutorService a() {
        try {
            ExecutorService executorService = this.e;
            if (executorService == null || executorService.isShutdown()) {
                this.e = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(128), d);
            }
        } catch (Throwable unused) {
        }
        return this.e;
    }
}
