package com.amap.api.col.s;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ej$a {
    private ThreadFactory a;
    private Thread$UncaughtExceptionHandler b;
    private String c;
    private Integer d;
    private Boolean e;
    private int f = ej.e();
    private int g = ej.f();
    private int h = 30;
    private BlockingQueue<Runnable> i;

    private void b() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }

    public static /* synthetic */ int c(ej$a ej_a) {
        return ej_a.h;
    }

    public static /* synthetic */ BlockingQueue d(ej$a ej_a) {
        return ej_a.i;
    }

    public static /* synthetic */ String e(ej$a ej_a) {
        return ej_a.c;
    }

    public static /* synthetic */ Integer f(ej$a ej_a) {
        return ej_a.d;
    }

    public static /* synthetic */ Boolean g(ej$a ej_a) {
        return ej_a.e;
    }

    public static /* synthetic */ Thread$UncaughtExceptionHandler h(ej$a ej_a) {
        return ej_a.b;
    }

    public final ej a() {
        ej ejVar = new ej(this, (byte) 0);
        b();
        return ejVar;
    }

    public final ej$a a(String str) {
        this.c = str;
        return this;
    }

    public static /* synthetic */ ThreadFactory a(ej$a ej_a) {
        return ej_a.a;
    }

    public static /* synthetic */ int b(ej$a ej_a) {
        return ej_a.f;
    }
}
