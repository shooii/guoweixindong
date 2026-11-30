package com.amap.api.col.s;

import android.content.Context;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt {
    static boolean a = false;
    static int b = 20;
    private static int c = 20;
    private static WeakReference<Cdo> d;
    private static int e;

    public static /* synthetic */ void a(Context context, byte[] bArr) throws IOException {
        Cdo cdoA = du.a(d);
        du.a(context, cdoA, cq.h, 1000, 307200, WakedResultReceiver.WAKE_TYPE_KEY);
        if (cdoA.e == null) {
            cdoA.e = new cw();
        }
        try {
            dp.a(Integer.toString(new Random().nextInt(100)) + Long.toString(System.nanoTime()), bArr, cdoA);
        } catch (Throwable th) {
            cs.c(th, "stm", "wts");
        }
    }

    public static /* synthetic */ int b() {
        return c;
    }

    public static /* synthetic */ int c() {
        return e;
    }

    public static synchronized void a(ds dsVar, Context context) {
        ek.a().b(new dt$a(context, dt$a.a, dsVar));
    }

    public static synchronized void a(List<ds> list, Context context) {
        if (list != null) {
            try {
                if (list.size() != 0) {
                    ek.a().b(new dt$a(context, dt$a.b, list));
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(Context context) {
        ek.a().b(new dt$a(context, dt$a.c));
    }

    public static /* synthetic */ WeakReference a() {
        return d;
    }
}
