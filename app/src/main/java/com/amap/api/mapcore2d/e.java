package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
abstract class e {
    protected int a;
    protected int b;
    private Handler c = null;
    private int d = 0;
    private boolean e = false;
    private boolean f = true;
    private Runnable g = new e$1(this);

    public e(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static /* synthetic */ void a(e eVar) {
        eVar.h();
    }

    public static /* synthetic */ Handler b(e eVar) {
        return eVar.c;
    }

    public static /* synthetic */ boolean c(e eVar) {
        return eVar.f;
    }

    private void g() {
        this.e = false;
    }

    private void h() {
        int i = this.d + this.b;
        this.d = i;
        int i2 = this.a;
        if (i2 == -1 || i <= i2) {
            return;
        }
        g();
        b(true);
    }

    private void i() {
        Handler handler = this.c;
        if (handler != null) {
            handler.post(this.g);
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void c();

    public void d() {
        if (!f()) {
            this.c = new Handler(Looper.getMainLooper());
            this.e = true;
            this.f = false;
            this.d = 0;
        }
        i();
    }

    public void e() {
        n.a().b();
        g();
        this.g.run();
    }

    public boolean f() {
        return this.e;
    }

    public void b(boolean z) {
        this.f = z;
    }

    public static /* synthetic */ Handler a(e eVar, Handler handler) {
        eVar.c = handler;
        return handler;
    }

    public void a(int i) {
        this.a = i;
    }

    public void a(boolean z) {
        this.e = z;
    }

    public static /* synthetic */ void d(e eVar) {
        eVar.i();
    }
}
