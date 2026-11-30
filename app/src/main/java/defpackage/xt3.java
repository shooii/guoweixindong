package defpackage;

import android.os.SystemClock;
import androidx.media3.exoplayer.g;
import com.google.common.collect.p;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xt3 {
    public static final cv2$b u = new cv2$b(new Object());
    public final iz4 a;
    public final cv2$b b;
    public final long c;
    public final long d;
    public final int e;
    public final g f;
    public final boolean g;
    public final e25 h;
    public final n25 i;
    public final List j;
    public final cv2$b k;
    public final boolean l;
    public final int m;
    public final int n;
    public final zt3 o;
    public final boolean p;
    public volatile long q;
    public volatile long r;
    public volatile long s;
    public volatile long t;

    public xt3(iz4 iz4Var, cv2$b cv2_b, long j, long j2, int i, g gVar, boolean z, e25 e25Var, n25 n25Var, List list, cv2$b cv2_b2, boolean z2, int i2, int i3, zt3 zt3Var, long j3, long j4, long j5, long j6, boolean z3) {
        this.a = iz4Var;
        this.b = cv2_b;
        this.c = j;
        this.d = j2;
        this.e = i;
        this.f = gVar;
        this.g = z;
        this.h = e25Var;
        this.i = n25Var;
        this.j = list;
        this.k = cv2_b2;
        this.l = z2;
        this.m = i2;
        this.n = i3;
        this.o = zt3Var;
        this.q = j3;
        this.r = j4;
        this.s = j5;
        this.t = j6;
        this.p = z3;
    }

    public static xt3 k(n25 n25Var) {
        iz4 iz4Var = iz4.a;
        cv2$b cv2_b = u;
        return new xt3(iz4Var, cv2_b, -9223372036854775807L, 0L, 1, null, false, e25.d, n25Var, p.of(), cv2_b, false, 1, 0, zt3.d, 0L, 0L, 0L, 0L, false);
    }

    public static cv2$b l() {
        return u;
    }

    public xt3 a() {
        return new xt3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, m(), SystemClock.elapsedRealtime(), this.p);
    }

    public xt3 b(boolean z) {
        return new xt3(this.a, this.b, this.c, this.d, this.e, this.f, z, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public xt3 c(cv2$b cv2_b) {
        return new xt3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, cv2_b, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public xt3 d(cv2$b cv2_b, long j, long j2, long j3, long j4, e25 e25Var, n25 n25Var, List list) {
        return new xt3(this.a, cv2_b, j2, j3, this.e, this.f, this.g, e25Var, n25Var, list, this.k, this.l, this.m, this.n, this.o, this.q, j4, j, SystemClock.elapsedRealtime(), this.p);
    }

    public xt3 e(boolean z, int i, int i2) {
        return new xt3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, z, i, i2, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public xt3 f(g gVar) {
        return new xt3(this.a, this.b, this.c, this.d, this.e, gVar, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public xt3 g(zt3 zt3Var) {
        return new xt3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, zt3Var, this.q, this.r, this.s, this.t, this.p);
    }

    public xt3 h(int i) {
        return new xt3(this.a, this.b, this.c, this.d, i, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public xt3 i(boolean z) {
        return new xt3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, z);
    }

    public xt3 j(iz4 iz4Var) {
        return new xt3(iz4Var, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.q, this.r, this.s, this.t, this.p);
    }

    public long m() {
        long j;
        long j2;
        if (!n()) {
            return this.s;
        }
        do {
            j = this.t;
            j2 = this.s;
        } while (j != this.t);
        return f85.O0(f85.r1(j2) + ((long) ((SystemClock.elapsedRealtime() - j) * this.o.a)));
    }

    public boolean n() {
        return this.e == 3 && this.l && this.n == 0;
    }

    public void o(long j) {
        this.s = j;
        this.t = SystemClock.elapsedRealtime();
    }
}
