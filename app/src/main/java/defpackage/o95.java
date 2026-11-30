package defpackage;

import android.content.Context;
import android.view.Surface;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o95 {
    public final o95$b a;
    public final q95 b;
    public final long c;
    public boolean d;
    public long g;
    public boolean j;
    public boolean m;
    public boolean n;
    public boolean o;
    public int e = 0;
    public long f = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public long i = -9223372036854775807L;
    public float k = 1.0f;
    public jc0 l = jc0.a;

    public o95(Context context, o95$b o95_b, long j) {
        this.a = o95_b;
        this.c = j;
        this.b = new q95(context);
    }

    public void a() {
        if (this.e == 0) {
            this.e = 1;
        }
    }

    public final long b(long j, long j2, long j3) {
        long j4 = (long) ((j3 - j) / ((double) this.k));
        return this.d ? j4 - (f85.O0(this.l.d()) - j2) : j4;
    }

    public int c(long j, long j2, long j3, long j4, boolean z, boolean z2, o95$a o95_a) {
        o95$a.a(o95_a);
        if (this.d && this.f == -9223372036854775807L) {
            this.f = j2;
        }
        if (this.h != j) {
            this.b.f(j);
            this.h = j;
        }
        o95$a.c(o95_a, b(j2, j3, j));
        if (z && !z2) {
            return 3;
        }
        if (!this.m) {
            if (this.a.C(o95$a.b(o95_a), j2, j3, z2, true)) {
                return 4;
            }
            if (this.d && o95$a.b(o95_a) < 30000) {
                return 3;
            }
            this.n = true;
            return 5;
        }
        if (q(j2, o95$a.b(o95_a), j4)) {
            return 0;
        }
        if (!this.d || j2 == this.f) {
            return 5;
        }
        long jNanoTime = this.l.nanoTime();
        o95$a.e(o95_a, this.b.a((o95$a.b(o95_a) * 1000) + jNanoTime, j));
        o95$a.c(o95_a, (o95$a.d(o95_a) - jNanoTime) / 1000);
        boolean z3 = (this.i == -9223372036854775807L || this.j) ? false : true;
        if (this.a.C(o95$a.b(o95_a), j2, j3, z2, z3)) {
            return 4;
        }
        if (this.a.M(o95$a.b(o95_a), j3, z2)) {
            return z3 ? 3 : 2;
        }
        return o95$a.b(o95_a) > 50000 ? 5 : 1;
    }

    public boolean d(boolean z) {
        if (z && (this.e == 3 || (!this.m && this.n))) {
            this.i = -9223372036854775807L;
            return true;
        }
        if (this.i == -9223372036854775807L) {
            return false;
        }
        if (this.l.d() < this.i) {
            return true;
        }
        this.i = -9223372036854775807L;
        return false;
    }

    public void e(boolean z) {
        this.j = z;
        this.i = this.c > 0 ? this.l.d() + this.c : -9223372036854775807L;
    }

    public final void f(int i) {
        this.e = Math.min(this.e, i);
    }

    public boolean g() {
        boolean z = this.e != 3;
        this.e = 3;
        this.g = f85.O0(this.l.d());
        return z;
    }

    public void h() {
        this.d = true;
        this.g = f85.O0(this.l.d());
        this.b.i();
    }

    public void i() {
        this.d = false;
        this.i = -9223372036854775807L;
        this.b.j();
    }

    public void j(int i) {
        if (i == 0) {
            this.e = 1;
        } else if (i == 1) {
            this.e = 0;
        } else {
            if (i != 2) {
                mq5.a();
                return;
            }
            f(2);
        }
        this.b.h();
    }

    public void k() {
        this.b.h();
        this.h = -9223372036854775807L;
        this.f = -9223372036854775807L;
        f(1);
        this.i = -9223372036854775807L;
    }

    public void l(int i) {
        this.b.m(i);
    }

    public void m(jc0 jc0Var) {
        this.l = jc0Var;
    }

    public void n(float f) {
        this.b.e(f);
    }

    public void o(Surface surface) {
        this.m = surface != null;
        this.n = false;
        this.b.k(surface);
        f(1);
    }

    public void p(float f) {
        fw3.d(f > BitmapDescriptorFactory.HUE_RED);
        if (f == this.k) {
            return;
        }
        this.k = f;
        this.b.g(f);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045 A[RETURN] */
    public final boolean q(long j, long j2, long j3) {
        if (this.i != -9223372036854775807L && !this.j) {
            return false;
        }
        int i = this.e;
        if (i == 0) {
            return this.d;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return j >= j3;
        }
        if (i != 3) {
            mq5.a();
            return false;
        }
        long jO0 = f85.O0(this.l.d()) - this.g;
        if (this.d) {
            if (!this.o) {
                long j4 = this.f;
                if (j4 != -9223372036854775807L && j4 != j) {
                    if (this.a.y(j2, jO0)) {
                        return true;
                    }
                }
            } else if (this.a.y(j2, jO0)) {
                return true;
            }
        }
        return false;
    }
}
