package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hq4 implements g25 {
    public final g25 a;
    public final eq4$a b;
    public eq4 h;
    public zr1 i;
    public boolean j;
    public final zl0 c = new zl0();
    public int e = 0;
    public int f = 0;
    public byte[] g = f85.f;
    public final op3 d = new op3();

    public hq4(g25 g25Var, eq4$a eq4_a) {
        this.a = g25Var;
        this.b = eq4_a;
    }

    public static /* synthetic */ void h(hq4 hq4Var, long j, int i, dm0 dm0Var) {
        hq4Var.j(dm0Var, j, i);
    }

    @Override // defpackage.g25
    public void b(long j, int i, int i2, int i3, g25$a g25_a) {
        int i4;
        if (this.h == null) {
            this.a.b(j, i, i2, i3, g25_a);
            return;
        }
        fw3.e(g25_a == null, "DRM on subtitles is not supported");
        int i5 = (this.f - i3) - i2;
        try {
            i4 = i5;
            try {
                this.h.a(this.g, i4, i2, eq4$b.b(), new gq4(this, j, i));
            } catch (RuntimeException e) {
                e = e;
                RuntimeException runtimeException = e;
                if (!this.j) {
                    throw runtimeException;
                }
                nn2.i("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            }
        } catch (RuntimeException e2) {
            e = e2;
            i4 = i5;
        }
        int i6 = i4 + i2;
        this.e = i6;
        if (i6 == this.f) {
            this.e = 0;
            this.f = 0;
        }
    }

    @Override // defpackage.g25
    public void c(op3 op3Var, int i, int i2) {
        if (this.h == null) {
            this.a.c(op3Var, i, i2);
            return;
        }
        i(i);
        op3Var.u(this.g, this.f, i);
        this.f += i;
    }

    @Override // defpackage.g25
    public int f(ln0 ln0Var, int i, boolean z, int i2) throws EOFException {
        if (this.h == null) {
            return this.a.f(ln0Var, i, z, i2);
        }
        i(i);
        int i3 = ln0Var.read(this.g, this.f, i);
        if (i3 != -1) {
            this.f += i3;
            return i3;
        }
        if (z) {
            return -1;
        }
        xk5.a();
        return 0;
    }

    @Override // defpackage.g25
    public void g(zr1 zr1Var) {
        fw3.n(zr1Var.o);
        fw3.d(vz2.i(zr1Var.o) == 3);
        if (!zr1Var.equals(this.i)) {
            this.i = zr1Var;
            this.h = this.b.a(zr1Var) ? this.b.b(zr1Var) : null;
        }
        eq4 eq4Var = this.h;
        g25 g25Var = this.a;
        if (eq4Var == null) {
            g25Var.g(zr1Var);
        } else {
            g25Var.g(zr1Var.b().y0("application/x-media3-cues").U(zr1Var.o).C0(Long.MAX_VALUE).Y(this.b.c(zr1Var)).P());
        }
    }

    public final void i(int i) {
        int length = this.g.length;
        int i2 = this.f;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.e;
        int iMax = Math.max(i3 * 2, i + i3);
        byte[] bArr = this.g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.e, bArr2, 0, i3);
        this.e = 0;
        this.f = i3;
        this.g = bArr2;
    }

    public final void j(dm0 dm0Var, long j, int i) {
        long j2;
        fw3.n(this.i);
        byte[] bArrA = this.c.a(dm0Var.a, dm0Var.c);
        this.d.c0(bArrA);
        this.a.a(this.d, bArrA.length);
        long j3 = dm0Var.b;
        zr1 zr1Var = this.i;
        if (j3 == -9223372036854775807L) {
            fw3.s(zr1Var.t == Long.MAX_VALUE);
            j2 = j;
        } else {
            long j4 = zr1Var.t;
            j2 = j4 == Long.MAX_VALUE ? j3 + j : j3 + j4;
        }
        this.a.b(j2, i | 1, bArrA.length, 0, null);
    }

    public void k(boolean z) {
        this.j = z;
    }
}
