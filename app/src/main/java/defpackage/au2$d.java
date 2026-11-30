package defpackage;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class au2$d {
    public final Context a;
    public boolean b;
    public jt2$b d;
    public long e;
    public boolean f;
    public Handler g;
    public fa5 h;
    public int i;
    public ga5 k;
    public boolean l;
    public boolean n;
    public tt2 c = tt2.a;
    public float j = 30.0f;
    public long m = -9223372036854775807L;

    public au2$d(Context context) {
        this.a = context;
        this.d = jt2$b.a(context);
    }

    public static /* synthetic */ Context a(au2$d au2_d) {
        return au2_d.a;
    }

    public static /* synthetic */ jt2$b b(au2$d au2_d) {
        return au2_d.d;
    }

    public static /* synthetic */ boolean c(au2$d au2_d) {
        return au2_d.l;
    }

    public static /* synthetic */ long d(au2$d au2_d) {
        return au2_d.m;
    }

    public static /* synthetic */ boolean e(au2$d au2_d) {
        return au2_d.n;
    }

    public static /* synthetic */ tt2 f(au2$d au2_d) {
        return au2_d.c;
    }

    public static /* synthetic */ boolean g(au2$d au2_d) {
        return au2_d.f;
    }

    public static /* synthetic */ float h(au2$d au2_d) {
        return au2_d.j;
    }

    public static /* synthetic */ int i(au2$d au2_d) {
        return au2_d.i;
    }

    public static /* synthetic */ ga5 j(au2$d au2_d) {
        return au2_d.k;
    }

    public static /* synthetic */ Handler k(au2$d au2_d) {
        return au2_d.g;
    }

    public static /* synthetic */ fa5 l(au2$d au2_d) {
        return au2_d.h;
    }

    public static /* synthetic */ long m(au2$d au2_d) {
        return au2_d.e;
    }

    public au2 n() {
        fw3.s(!this.b);
        Handler handler = this.g;
        fw3.s((handler == null && this.h == null) || !(handler == null || this.h == null));
        this.b = true;
        return new au2(this);
    }

    public au2$d o(boolean z) {
        this.n = z;
        return this;
    }

    public au2$d p(long j) {
        this.m = j;
        return this;
    }

    public au2$d q(boolean z) {
        this.l = z;
        return this;
    }

    public au2$d r(long j) {
        this.e = j;
        return this;
    }

    public au2$d s(jt2$b jt2_b) {
        this.d = jt2_b;
        return this;
    }

    public au2$d t(boolean z) {
        this.f = z;
        return this;
    }

    public au2$d u(Handler handler) {
        this.g = handler;
        return this;
    }

    public au2$d v(fa5 fa5Var) {
        this.h = fa5Var;
        return this;
    }

    public au2$d w(int i) {
        this.i = i;
        return this;
    }

    public au2$d x(tt2 tt2Var) {
        this.c = tt2Var;
        return this;
    }
}
