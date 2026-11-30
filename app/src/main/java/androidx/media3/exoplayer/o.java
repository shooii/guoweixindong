package androidx.media3.exoplayer;

import android.os.Looper;
import defpackage.iz4;
import defpackage.jc0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o {
    public final o$b a;
    public final o$a b;
    public final jc0 c;
    public final iz4 d;
    public int e;
    public Object f;
    public Looper g;
    public int h;
    public long i = -9223372036854775807L;
    public boolean j = true;
    public boolean k;
    public boolean l;
    public boolean m;
    public boolean n;

    public o(o$a o_a, o$b o_b, iz4 iz4Var, int i, jc0 jc0Var, Looper looper) {
        this.b = o_a;
        this.a = o_b;
        this.d = iz4Var;
        this.g = looper;
        this.c = jc0Var;
        this.h = i;
    }

    public boolean a() {
        return this.j;
    }

    public Looper b() {
        return this.g;
    }

    public int c() {
        return this.h;
    }

    public Object d() {
        return this.f;
    }

    public long e() {
        return this.i;
    }

    public o$b f() {
        return this.a;
    }

    public iz4 g() {
        return this.d;
    }

    public int h() {
        return this.e;
    }

    public synchronized boolean i() {
        return this.n;
    }

    public synchronized void j(boolean z) {
        this.l = z | this.l;
        this.m = true;
        notifyAll();
    }

    public o k() {
        fw3.s(!this.k);
        if (this.i == -9223372036854775807L) {
            fw3.d(this.j);
        }
        this.k = true;
        this.b.g(this);
        return this;
    }

    public o l(Object obj) {
        fw3.s(!this.k);
        this.f = obj;
        return this;
    }

    public o m(int i) {
        fw3.s(!this.k);
        this.e = i;
        return this;
    }
}
