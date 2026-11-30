package androidx.media3.exoplayer;

import android.os.SystemClock;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.eu2$g;
import defpackage.f85;
import defpackage.lm2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c implements lm2 {
    public final float a;
    public final float b;
    public final long c;
    public final float d;
    public final long e;
    public final long f;
    public final float g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public float n;
    public float o;
    public float p;
    public long q;
    public long r;
    public long s;

    public c(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = j;
        this.d = f3;
        this.e = j2;
        this.f = j3;
        this.g = f4;
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.k = -9223372036854775807L;
        this.l = -9223372036854775807L;
        this.o = f;
        this.n = f2;
        this.p = 1.0f;
        this.q = -9223372036854775807L;
        this.j = -9223372036854775807L;
        this.m = -9223372036854775807L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
    }

    public static long h(long j, long j2, float f) {
        return (long) ((j * f) + ((1.0f - f) * j2));
    }

    @Override // defpackage.lm2
    public float a(long j, long j2) {
        if (this.h == -9223372036854775807L) {
            return 1.0f;
        }
        i(j, j2);
        if (this.q != -9223372036854775807L && SystemClock.elapsedRealtime() - this.q < this.c) {
            return this.p;
        }
        this.q = SystemClock.elapsedRealtime();
        f(j);
        long j3 = j - this.m;
        if (Math.abs(j3) < this.e) {
            this.p = 1.0f;
            return 1.0f;
        }
        float fM = f85.m((this.d * j3) + 1.0f, this.o, this.n);
        this.p = fM;
        return fM;
    }

    @Override // defpackage.lm2
    public long b() {
        return this.m;
    }

    @Override // defpackage.lm2
    public void c() {
        long j = this.m;
        if (j == -9223372036854775807L) {
            return;
        }
        long j2 = j + this.f;
        this.m = j2;
        long j3 = this.l;
        if (j3 != -9223372036854775807L && j2 > j3) {
            this.m = j3;
        }
        this.q = -9223372036854775807L;
    }

    @Override // defpackage.lm2
    public void d(eu2$g eu2_g) {
        this.h = f85.O0(eu2_g.a);
        this.k = f85.O0(eu2_g.b);
        this.l = f85.O0(eu2_g.c);
        float f = eu2_g.d;
        if (f == -3.4028235E38f) {
            f = this.a;
        }
        this.o = f;
        float f2 = eu2_g.e;
        if (f2 == -3.4028235E38f) {
            f2 = this.b;
        }
        this.n = f2;
        if (f == 1.0f && f2 == 1.0f) {
            this.h = -9223372036854775807L;
        }
        g();
    }

    @Override // defpackage.lm2
    public void e(long j) {
        this.i = j;
        g();
    }

    public final void f(long j) {
        long j2 = this.r + (this.s * 3);
        if (this.m > j2) {
            float fO0 = f85.O0(this.c);
            this.m = jp2.d(new long[]{j2, this.j, this.m - (((long) ((this.p - 1.0f) * fO0)) + ((long) ((this.n - 1.0f) * fO0)))});
            return;
        }
        long jO = f85.o(j - ((long) (Math.max(BitmapDescriptorFactory.HUE_RED, this.p - 1.0f) / this.d)), this.m, j2);
        this.m = jO;
        long j3 = this.l;
        if (j3 == -9223372036854775807L || jO <= j3) {
            return;
        }
        this.m = j3;
    }

    public final void g() {
        long j;
        long j2 = this.h;
        if (j2 != -9223372036854775807L) {
            j = this.i;
            if (j == -9223372036854775807L) {
                long j3 = this.k;
                if (j3 != -9223372036854775807L && j2 < j3) {
                    j2 = j3;
                }
                j = this.l;
                if (j == -9223372036854775807L || j2 <= j) {
                    j = j2;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.j == j) {
            return;
        }
        this.j = j;
        this.m = j;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.q = -9223372036854775807L;
    }

    public final void i(long j, long j2) {
        long j3 = j - j2;
        long j4 = this.r;
        if (j4 == -9223372036854775807L) {
            this.r = j3;
            this.s = 0L;
        } else {
            long jMax = Math.max(j3, h(j4, j3, this.g));
            this.r = jMax;
            this.s = h(this.s, Math.abs(j3 - jMax), this.g);
        }
    }

    public /* synthetic */ c(float f, float f2, long j, float f3, long j2, long j3, float f4, c$a c_a) {
        this(f, f2, j, f3, j2, j3, f4);
    }
}
