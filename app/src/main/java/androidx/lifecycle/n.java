package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.uk2;
import defpackage.vx3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n implements uk2 {
    public static final n$b i = new n$b(null);
    public static final n j = new n();
    public int a;
    public int b;
    public Handler e;
    public boolean c = true;
    public boolean d = true;
    public final j f = new j(this);
    public final Runnable g = new vx3(this);
    public final p$a h = new n$d(this);

    public static void a(n nVar) {
        nVar.h();
        nVar.i();
    }

    public static final /* synthetic */ n b() {
        return j;
    }

    public final void c() {
        int i2 = this.b - 1;
        this.b = i2;
        if (i2 == 0) {
            Handler handler = this.e;
            handler.getClass();
            handler.postDelayed(this.g, 700L);
        }
    }

    public final void d() {
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 == 1) {
            if (this.c) {
                this.f.h(g$a.ON_RESUME);
                this.c = false;
            } else {
                Handler handler = this.e;
                handler.getClass();
                handler.removeCallbacks(this.g);
            }
        }
    }

    public final void e() {
        int i2 = this.a + 1;
        this.a = i2;
        if (i2 == 1 && this.d) {
            this.f.h(g$a.ON_START);
            this.d = false;
        }
    }

    public final void f() {
        this.a--;
        i();
    }

    public final void g(Context context) {
        context.getClass();
        this.e = new Handler();
        this.f.h(g$a.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new n$c(this));
    }

    @Override // defpackage.uk2
    public g getLifecycle() {
        return this.f;
    }

    public final void h() {
        if (this.b == 0) {
            this.c = true;
            this.f.h(g$a.ON_PAUSE);
        }
    }

    public final void i() {
        if (this.a == 0 && this.c) {
            this.f.h(g$a.ON_STOP);
            this.d = true;
        }
    }
}
