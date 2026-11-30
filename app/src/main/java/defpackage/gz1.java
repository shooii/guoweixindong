package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gz1 implements x61 {
    public static final float[] m = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public final p75 a;
    public final String b;
    public final op3 c;
    public final n33 f;
    public gz1$b g;
    public long h;
    public String i;
    public g25 j;
    public boolean k;
    public final boolean[] d = new boolean[4];
    public final gz1$a e = new gz1$a(128);
    public long l = -9223372036854775807L;

    public gz1(p75 p75Var, String str) {
        this.a = p75Var;
        this.b = str;
        if (p75Var != null) {
            this.f = new n33(178, 128);
            this.c = new op3();
        } else {
            this.f = null;
            this.c = null;
        }
    }

    public static zr1 b(gz1$a gz1_a, int i, String str, String str2) {
        byte[] bArrCopyOf = Arrays.copyOf(gz1_a.e, gz1_a.c);
        np3 np3Var = new np3(bArrCopyOf);
        np3Var.s(i);
        np3Var.s(4);
        np3Var.q();
        np3Var.r(8);
        if (np3Var.g()) {
            np3Var.r(4);
            np3Var.r(3);
        }
        int iH = np3Var.h(4);
        float f = 1.0f;
        if (iH == 15) {
            int iH2 = np3Var.h(8);
            int iH3 = np3Var.h(8);
            if (iH3 == 0) {
                nn2.h("H263Reader", "Invalid aspect ratio");
            } else {
                f = iH2 / iH3;
            }
        } else {
            float[] fArr = m;
            if (iH < fArr.length) {
                f = fArr[iH];
            } else {
                nn2.h("H263Reader", "Invalid aspect ratio");
            }
        }
        if (np3Var.g()) {
            np3Var.r(2);
            np3Var.r(1);
            if (np3Var.g()) {
                np3Var.r(15);
                np3Var.q();
                np3Var.r(15);
                np3Var.q();
                np3Var.r(15);
                np3Var.q();
                np3Var.r(3);
                np3Var.r(11);
                np3Var.q();
                np3Var.r(15);
                np3Var.q();
            }
        }
        if (np3Var.h(2) != 0) {
            nn2.h("H263Reader", "Unhandled video object layer shape");
        }
        np3Var.q();
        int iH4 = np3Var.h(16);
        np3Var.q();
        if (np3Var.g()) {
            if (iH4 == 0) {
                nn2.h("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = iH4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                np3Var.r(i2);
            }
        }
        np3Var.q();
        int iH5 = np3Var.h(13);
        np3Var.q();
        int iH6 = np3Var.h(13);
        np3Var.q();
        np3Var.q();
        return new zr1$b().j0(str).W(str2).y0("video/mp4v-es").D0(iH5).h0(iH6).u0(f).k0(Collections.singletonList(bArrCopyOf)).P();
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) {
        fw3.n(this.g);
        fw3.n(this.j);
        int iG = op3Var.g();
        int iJ = op3Var.j();
        byte[] bArrF = op3Var.f();
        this.h += (long) op3Var.a();
        this.j.a(op3Var, op3Var.a());
        while (true) {
            int iE = o33.e(bArrF, iG, iJ, this.d);
            if (iE == iJ) {
                break;
            }
            int i = iE + 3;
            int i2 = op3Var.f()[i] & Command.INFO_MAX_PACKET_SIZE;
            int i3 = iE - iG;
            int i4 = 0;
            if (!this.k) {
                if (i3 > 0) {
                    this.e.a(bArrF, iG, iE);
                }
                if (this.e.b(i2, i3 < 0 ? -i3 : 0)) {
                    g25 g25Var = this.j;
                    gz1$a gz1_a = this.e;
                    g25Var.g(b(gz1_a, gz1_a.d, (String) fw3.n(this.i), this.b));
                    this.k = true;
                }
            }
            this.g.a(bArrF, iG, iE);
            n33 n33Var = this.f;
            if (n33Var != null) {
                if (i3 > 0) {
                    n33Var.a(bArrF, iG, iE);
                } else {
                    i4 = -i3;
                }
                if (this.f.b(i4)) {
                    n33 n33Var2 = this.f;
                    ((op3) f85.h(this.c)).d0(this.f.d, o33.M(n33Var2.d, n33Var2.e));
                    ((p75) f85.h(this.a)).b(this.l, this.c);
                }
                if (i2 == 178 && op3Var.f()[iE + 2] == 1) {
                    this.f.e(i2);
                }
            }
            int i5 = iJ - iE;
            this.g.b(this.h - ((long) i5), i5, this.k);
            this.g.c(i2, this.l);
            iG = i;
        }
        if (!this.k) {
            this.e.a(bArrF, iG, iJ);
        }
        this.g.a(bArrF, iG, iJ);
        n33 n33Var3 = this.f;
        if (n33Var3 != null) {
            n33Var3.a(bArrF, iG, iJ);
        }
    }

    @Override // defpackage.x61
    public void c() {
        o33.c(this.d);
        this.e.c();
        gz1$b gz1_b = this.g;
        if (gz1_b != null) {
            gz1_b.d();
        }
        n33 n33Var = this.f;
        if (n33Var != null) {
            n33Var.d();
        }
        this.h = 0L;
        this.l = -9223372036854775807L;
    }

    @Override // defpackage.x61
    public void d(boolean z) {
        fw3.n(this.g);
        if (z) {
            this.g.b(this.h, 0, this.k);
            this.g.d();
        }
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.i = i45_d.b();
        g25 g25VarQ = pd1Var.q(i45_d.c(), 2);
        this.j = g25VarQ;
        this.g = new gz1$b(g25VarQ);
        p75 p75Var = this.a;
        if (p75Var != null) {
            p75Var.c(pd1Var, i45_d);
        }
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.l = j;
    }
}
