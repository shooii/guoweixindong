package com.amap.api.col.s;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cs extends cp implements Thread$UncaughtExceptionHandler {
    private static WeakReference<Context> f;
    private Context d;
    private static Set<Integer> e = Collections.synchronizedSet(new HashSet());
    private static final ThreadFactory g = new cs$2();

    private cs(Context context) {
        this.d = context;
        try {
            Thread$UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            this.b = defaultUncaughtExceptionHandler;
            if (defaultUncaughtExceptionHandler == null) {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
                return;
            }
            String string = defaultUncaughtExceptionHandler.toString();
            if (!string.startsWith("com.amap.apis.utils.core.dynamiccore") && (string.indexOf("com.amap.api") != -1 || string.indexOf("com.loc") != -1)) {
                this.c = false;
            } else {
                Thread.setDefaultUncaughtExceptionHandler(this);
                this.c = true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static synchronized cs a(Context context, cc ccVar) throws bq {
        if (ccVar == null) {
            throw new bq("sdk info is null");
        }
        if (ccVar.b() == null || "".equals(ccVar.b())) {
            throw new bq("sdk name is invalid");
        }
        try {
            if (!e.add(Integer.valueOf(ccVar.hashCode()))) {
                return (cs) cp.a;
            }
            cp csVar = cp.a;
            if (csVar == null) {
                csVar = new cs(context);
                cp.a = csVar;
            } else {
                csVar.c = false;
            }
            csVar.a(ccVar, csVar.c);
            return (cs) cp.a;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void b() {
        WeakReference<Context> weakReference = f;
        if (weakReference != null && weakReference.get() != null) {
            cq.a(f.get());
            return;
        }
        cp cpVar = cp.a;
        if (cpVar != null) {
            cpVar.a();
        }
    }

    public static synchronized cs c() {
        return (cs) cp.a;
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        if (th == null) {
            return;
        }
        a(th, 0, null, null);
        Thread$UncaughtExceptionHandler thread$UncaughtExceptionHandler = this.b;
        if (thread$UncaughtExceptionHandler != null) {
            try {
                Thread.setDefaultUncaughtExceptionHandler(thread$UncaughtExceptionHandler);
            } catch (Throwable unused) {
            }
            this.b.uncaughtException(thread, th);
        }
    }

    public static void c(Throwable th, String str, String str2) {
        try {
            cp cpVar = cp.a;
            if (cpVar != null) {
                cpVar.a(th, 1, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public final void b(Throwable th, String str, String str2) {
        if (th == null) {
            return;
        }
        try {
            a(th, 1, str, str2);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static void b(cc ccVar, String str, String str2) {
        try {
            cp cpVar = cp.a;
            if (cpVar != null) {
                cpVar.a(ccVar, str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ Context a(cs csVar) {
        return csVar.d;
    }

    @Override // com.amap.api.col.s.cp
    public final void a(cc ccVar, String str, String str2) {
        ct.a(ccVar, this.d, str2, str);
    }

    @Override // com.amap.api.col.s.cp
    public final void a(Throwable th, int i, String str, String str2) {
        ct.a(this.d, th, i, str, str2);
    }

    @Override // com.amap.api.col.s.cp
    public final void a() {
        cq.a(this.d);
    }

    @Override // com.amap.api.col.s.cp
    public final void a(cc ccVar, boolean z) {
        try {
            ek.a().b(new cs$1(this, ccVar, z));
        } catch (RejectedExecutionException unused) {
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void a(cc ccVar, String str, String str2, String str3, String str4) {
        a(ccVar, str, str2, str3, "", str4);
    }

    public static void a(cc ccVar, String str, String str2, String str3, String str4, String str5) {
        try {
            if (cp.a != null) {
                cp.a.a(ccVar, "path:" + str + ",type:" + str2 + ",gsid:" + str3 + ",csid:" + str4 + ",code:" + str5, "networkError");
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(cc ccVar, String str, bq bqVar) {
        a(ccVar, str, bqVar.c(), bqVar.d(), bqVar.e(), bqVar.b());
    }
}
