package defpackage;

import android.content.Context;
import android.os.Build$VERSION;
import android.view.Surface;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q95 {
    public final Context b;
    public boolean c;
    public q95$c d;
    public boolean e;
    public Surface f;
    public float h;
    public float i;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public final zp1 a = new zp1();
    public float g = -1.0f;
    public float j = 1.0f;
    public int k = 0;

    public q95(Context context) {
        this.b = context;
    }

    public static boolean b(long j, long j2) {
        return Math.abs(j - j2) <= 20000000;
    }

    public long a(long j, long j2) {
        long j3;
        float fA;
        float f;
        if (this.r == -1) {
            j3 = j;
        } else {
            if (this.a.e()) {
                fA = this.a.a() * (this.n - this.r);
                f = this.j;
            } else {
                fA = (j2 - this.t) * 1000;
                f = this.j;
            }
            long j4 = this.s + ((long) (fA / f));
            if (b(j, j4)) {
                j3 = j4;
            } else {
                l();
                j3 = j;
            }
        }
        this.o = this.n;
        this.p = j3;
        this.q = j2;
        q95$c q95_c = this.d;
        if (q95_c != null) {
            long j5 = q95_c.c;
            long j6 = this.d.d;
            if (j5 != -9223372036854775807L && j6 != -9223372036854775807L) {
                return d(j3, j5, j6) - ((j6 * 80) / 100);
            }
        }
        return j3;
    }

    public final void c() {
        Surface surface;
        if (Build$VERSION.SDK_INT < 30 || (surface = this.f) == null || this.k == Integer.MIN_VALUE || this.i == BitmapDescriptorFactory.HUE_RED || !surface.isValid()) {
            return;
        }
        this.i = BitmapDescriptorFactory.HUE_RED;
        q95$b.a(this.f, BitmapDescriptorFactory.HUE_RED);
    }

    public final long d(long j, long j2, long j3) {
        long j4;
        long j5;
        long j6 = j2 + (((j - j2) / j3) * j3);
        if (j <= j6) {
            j4 = j6 - j3;
        } else {
            j4 = j6;
            j6 += j3;
        }
        long j7 = j6 - j;
        long j8 = j - j4;
        long jAbs = Math.abs(j7 - j8);
        if (jAbs < j3 / 2) {
            long j9 = j3 / 4;
            j5 = 0;
            if (jAbs < j9) {
                long j10 = this.l;
                if (j10 != 0) {
                    this.m = j10;
                    j5 = j10;
                } else {
                    if (j7 < j8) {
                        j9 = -j9;
                    }
                    this.m = j9;
                    j5 = j9;
                }
            } else {
                this.m = 0L;
            }
        } else {
            j5 = this.l;
            this.m = j5;
        }
        return j7 + j5 < j8 ? j6 : j4;
    }

    public void e(float f) {
        this.g = f;
        this.a.g();
        n();
    }

    public void f(long j) {
        long j2 = this.o;
        if (j2 != -1) {
            this.r = j2;
            this.s = this.p;
            this.t = this.q;
            this.l = this.m;
        }
        this.n++;
        this.a.f(j * 1000);
        n();
    }

    public void g(float f) {
        this.j = f;
        o(false);
    }

    public void h() {
        l();
    }

    public void i() {
        this.e = true;
        l();
        if (!this.c) {
            this.d = q95$c.a(this.b);
        }
        q95$c q95_c = this.d;
        if (q95_c != null) {
            q95_c.c();
        }
        o(false);
    }

    public void j() {
        this.e = false;
        q95$c q95_c = this.d;
        if (q95_c != null) {
            q95_c.d();
        }
        c();
    }

    public void k(Surface surface) {
        if (this.f == surface) {
            return;
        }
        c();
        this.f = surface;
        o(true);
    }

    public final void l() {
        this.n = 0L;
        this.r = -1L;
        this.o = -1L;
        this.l = 0L;
        this.m = 0L;
    }

    public void m(int i) {
        if (this.k == i) {
            return;
        }
        this.k = i;
        o(true);
    }

    public final void n() {
        if (Build$VERSION.SDK_INT < 30 || this.f == null) {
            return;
        }
        float fB = this.a.e() ? this.a.b() : this.g;
        float f = this.h;
        if (fB == f) {
            return;
        }
        if (fB != -1.0f && f != -1.0f) {
            if (Math.abs(fB - this.h) < ((!this.a.e() || this.a.d() < 5000000000L) ? 1.0f : 0.1f)) {
                return;
            }
        } else if (fB == -1.0f && this.a.c() < 30) {
            return;
        }
        this.h = fB;
        o(false);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    public final void o(boolean z) {
        Surface surface;
        float f;
        if (Build$VERSION.SDK_INT < 30 || (surface = this.f) == null || this.k == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.e) {
            float f2 = this.h;
            if (f2 != -1.0f) {
                f = f2 * this.j;
            } else {
                f = BitmapDescriptorFactory.HUE_RED;
            }
        } else {
            f = BitmapDescriptorFactory.HUE_RED;
        }
        if (z || this.i != f) {
            this.i = f;
            q95$b.a(this.f, f);
        }
    }
}
