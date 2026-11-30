package com.amap.api.mapcore2d;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fe {
    static int a = 1000;
    static boolean b = false;
    static int c = 20;
    private static WeakReference<fa> d = null;
    private static int e = 10;

    public static synchronized void a(fd fdVar, Context context) {
        Cdo.d().submit(new fe$1(context, fdVar));
    }

    public static /* synthetic */ int b() {
        return e;
    }

    public static /* synthetic */ WeakReference a() {
        return d;
    }

    public static void a(Context context) {
        Cdo.d().submit(new fe$2(context));
    }
}
