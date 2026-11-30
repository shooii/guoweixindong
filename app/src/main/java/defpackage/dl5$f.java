package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import java.net.URL;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dl5$f {
    public long a = 0;
    public long b = 0;
    public dl5$c c = new dl5$c();
    public dl5$a d;
    public dl5$c e;
    public String f;
    public URL g;
    public final /* synthetic */ dl5 h;

    public dl5$f(dl5 dl5Var) {
        this.h = dl5Var;
    }

    public final void a() {
        this.c.h = SystemClock.elapsedRealtime() - this.b;
    }

    public final void b(int i) {
        "----errorcode-----".concat(String.valueOf(i));
        dl5.h();
        try {
            this.c.f = SystemClock.elapsedRealtime() - this.a;
            dl5$c dl5_c = this.c;
            dl5_c.m = i;
            if (dl5_c.b.e()) {
                uq5.s(false, this.c.e);
            }
            boolean zJ = dl5.j(this.h, this.c.e);
            if (zJ) {
                if (dl5.o(this.h) && !TextUtils.isEmpty(dl5.d(this.h)) && this.c.b.b()) {
                    uq5.J();
                }
                if (this.c.b.c()) {
                    uq5.s(this.c.b.c(), this.c.e);
                }
                uq5.H(this.e);
                uq5.r(false, this.d);
                uq5.C(this.c);
            }
            uq5.p(this.g.toString(), this.c.b.c(), true, zJ);
            this.c.toString();
            dl5.h();
        } catch (Throwable unused) {
        }
    }

    public final void c(long j) {
        this.c.l = new DecimalFormat("0.00").format(j / 1024.0f);
    }

    public final void d(fl5 fl5Var, URL url) {
        this.g = url;
        this.c.d = url.getPath();
        this.c.e = url.getHost();
        if (!TextUtils.isEmpty(dl5.d(this.h)) && fl5Var.D().b()) {
            dl5$c dl5_c = this.c;
            dl5_c.c = dl5_c.e.replace("[", "").replace("]", "");
            this.c.e = dl5.d(this.h);
        }
        if (fl5Var.D().b()) {
            fl5Var.g(this.c.e);
        }
        if (fl5Var.D().d()) {
            this.f = fl5Var.G();
        }
    }

    public final void e(gl5 gl5Var) {
        dl5$c dl5_cA;
        try {
            this.c.f = SystemClock.elapsedRealtime() - this.a;
            if (gl5Var != null) {
                gl5Var.f = this.c.b.c();
            }
            if (this.c.b.b()) {
                dl5$c dl5_c = this.c;
                if (dl5_c.f > 10000) {
                    uq5.s(false, dl5_c.e);
                }
            }
            if (this.c.b.d()) {
                uq5.s(false, this.f);
            }
            boolean zJ = dl5.j(this.h, this.c.e);
            if (zJ) {
                uq5.H(this.c);
                uq5.r(true, this.d);
                dl5$c dl5_c2 = this.c;
                if (dl5_c2.f > uq5.s && (dl5_cA = dl5_c2.a()) != null) {
                    dl5_cA.m = 1;
                    uq5.C(dl5_cA);
                    dl5_cA.toString();
                    dl5.h();
                }
            }
            uq5.p(this.g.toString(), this.c.b.c(), false, zJ);
            this.c.toString();
            dl5.h();
        } catch (Throwable unused) {
        }
    }

    public final void f() {
        this.c.i = SystemClock.elapsedRealtime() - this.b;
    }

    public final void g(int i) {
        this.c.n = i;
    }

    public final void h() {
        this.c.j = SystemClock.elapsedRealtime() - this.b;
    }

    public final void i() {
        dl5$c dl5_cA = this.c.a();
        if (this.c.f > uq5.s) {
            dl5_cA.m = 1;
        }
        uq5.l(dl5_cA);
    }
}
