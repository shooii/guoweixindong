package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class du3$b {
    public final Context a;
    public final o95 b;
    public t95$a c;
    public boolean d;
    public boolean f;
    public boolean g;
    public long h = 15000;
    public p95 i = new p95(1.0f);
    public jc0 e = jc0.a;

    public du3$b(Context context, o95 o95Var) {
        this.a = context.getApplicationContext();
        this.b = o95Var;
    }

    public static /* synthetic */ Context a(du3$b du3_b) {
        return du3_b.a;
    }

    public static /* synthetic */ t95$a b(du3$b du3_b) {
        return du3_b.c;
    }

    public static /* synthetic */ boolean c(du3$b du3_b) {
        return du3_b.d;
    }

    public static /* synthetic */ jc0 d(du3$b du3_b) {
        return du3_b.e;
    }

    public static /* synthetic */ long e(du3$b du3_b) {
        return du3_b.h;
    }

    public static /* synthetic */ p95 f(du3$b du3_b) {
        return du3_b.i;
    }

    public static /* synthetic */ o95 g(du3$b du3_b) {
        return du3_b.b;
    }

    public du3 h() {
        fw3.s(!this.f);
        if (this.c == null) {
            this.c = new du3$f(this.g);
        }
        du3 du3Var = new du3(this, null);
        this.f = true;
        return du3Var;
    }

    public du3$b i(long j) {
        this.h = j;
        return this;
    }

    public du3$b j(jc0 jc0Var) {
        this.e = jc0Var;
        return this;
    }

    public du3$b k(boolean z) {
        this.d = z;
        return this;
    }
}
