package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.OkHttpClient$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class m3 {
    public final OkHttpClient a;
    public final m3$b i;
    public final Handler b = new Handler(Looper.getMainLooper());
    public boolean c = false;
    public boolean d = false;
    public long e = 2000;
    public int f = 0;
    public double g = -1.0d;
    public int h = 0;
    public final Runnable j = new m3$a(this);

    public m3(m3$b m3_b) {
        this.i = m3_b;
        OkHttpClient$Builder okHttpClient$Builder = new OkHttpClient$Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = okHttpClient$Builder.connectTimeout(2L, timeUnit).readTimeout(3L, timeUnit).connectionPool(new ConnectionPool(5, 5L, TimeUnit.MINUTES)).build();
    }

    public static /* bridge */ /* synthetic */ double a(m3 m3Var) {
        return m3Var.g;
    }

    public static /* bridge */ /* synthetic */ OkHttpClient b(m3 m3Var) {
        return m3Var.a;
    }

    public static /* bridge */ /* synthetic */ int c(m3 m3Var) {
        return m3Var.f;
    }

    public static /* bridge */ /* synthetic */ boolean d(m3 m3Var) {
        return m3Var.d;
    }

    public static /* bridge */ /* synthetic */ boolean e(m3 m3Var) {
        return m3Var.c;
    }

    public static /* bridge */ /* synthetic */ m3$b f(m3 m3Var) {
        return m3Var.i;
    }

    public static /* bridge */ /* synthetic */ int g(m3 m3Var) {
        return m3Var.h;
    }

    public static /* bridge */ /* synthetic */ void h(m3 m3Var, double d) {
        m3Var.g = d;
    }

    public static /* bridge */ /* synthetic */ void i(m3 m3Var, int i) {
        m3Var.f = i;
    }

    public static /* bridge */ /* synthetic */ void j(m3 m3Var, boolean z) {
        m3Var.d = z;
    }

    public static /* bridge */ /* synthetic */ void k(m3 m3Var, int i) {
        m3Var.h = i;
    }

    public static /* bridge */ /* synthetic */ void l(m3 m3Var) {
        m3Var.o();
    }

    public static /* bridge */ /* synthetic */ String m(m3 m3Var, double d) {
        return m3Var.r(d);
    }

    public static /* bridge */ /* synthetic */ void n(m3 m3Var) {
        m3Var.s();
    }

    public final void o() {
        this.b.postDelayed(this.j, this.e);
    }

    public void p() {
        if (this.c) {
            return;
        }
        this.c = true;
        this.b.post(this.j);
    }

    public void q() {
        this.c = false;
        this.b.removeCallbacksAndMessages(null);
    }

    public final String r(double d) {
        if (d < 150.0d) {
            this.e = 5000L;
            return "GOOD";
        }
        if (d < 400.0d) {
            this.e = 3000L;
            return "NORMAL";
        }
        if (d < 800.0d) {
            this.e = 2000L;
            return "WEAK";
        }
        this.e = 1000L;
        return "POOR";
    }

    public final void s() {
        if (this.f >= 3) {
            this.e = 1000L;
        } else {
            this.e = 2000L;
        }
    }
}
