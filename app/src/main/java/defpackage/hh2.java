package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hh2 implements nd1 {
    public pd1 b;
    public int c;
    public int d;
    public int e;
    public w13 g;
    public od1 h;
    public im4 i;
    public l23 j;
    public final op3 a = new op3(2);
    public long f = -1;

    private void g() {
        ((pd1) fw3.n(this.b)).m();
        this.b.j(new xd4$b(-9223372036854775807L));
        this.c = 6;
    }

    public static w13 h(String str, long j) {
        u13 u13VarB;
        if (j == -1 || (u13VarB = zh5.b(str)) == null) {
            return null;
        }
        return u13VarB.a(j);
    }

    private void j(w13 w13Var) {
        ((pd1) fw3.n(this.b)).q(DataUtil.SIZE_1K, 4).g(new zr1$b().W("image/jpeg").r0(new wx2(w13Var)).P());
    }

    private void n(od1 od1Var) {
        String strK;
        if (this.d == 65505) {
            op3 op3Var = new op3(this.e);
            od1Var.readFully(op3Var.f(), 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(op3Var.K()) && (strK = op3Var.K()) != null) {
                w13 w13VarH = h(strK, od1Var.c());
                this.g = w13VarH;
                if (w13VarH != null) {
                    this.f = w13VarH.d;
                }
            }
        } else {
            od1Var.m(this.e);
        }
        this.c = 0;
    }

    private void p(od1 od1Var) {
        if (!od1Var.e(this.a.f(), 0, 1, true)) {
            g();
            return;
        }
        od1Var.g();
        if (this.j == null) {
            this.j = new l23(eq4$a.a, 8);
        }
        im4 im4Var = new im4(od1Var, this.f);
        this.i = im4Var;
        if (!this.j.c(im4Var)) {
            g();
        } else {
            this.j.f(new jm4(this.f, (pd1) fw3.n(this.b)));
            q();
        }
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            ((l23) fw3.n(this.j)).a(j, j2);
        }
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        int i = this.c;
        if (i == 0) {
            m(od1Var);
            return 0;
        }
        if (i == 1) {
            o(od1Var);
            return 0;
        }
        if (i == 2) {
            n(od1Var);
            return 0;
        }
        if (i == 4) {
            long position = od1Var.getPosition();
            long j = this.f;
            if (position != j) {
                xv3Var.a = j;
                return 1;
            }
            p(od1Var);
            return 0;
        }
        if (i != 5) {
            if (i == 6) {
                return -1;
            }
            mq5.a();
            return 0;
        }
        if (this.i == null || od1Var != this.h) {
            this.h = od1Var;
            this.i = new im4(od1Var, this.f);
        }
        int iB = ((l23) fw3.n(this.j)).b(this.i, xv3Var);
        if (iB == 1) {
            xv3Var.a += this.f;
        }
        return iB;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        int iL;
        if (k(od1Var) != 65496) {
            return false;
        }
        while (true) {
            int iK = k(od1Var);
            this.d = iK;
            if (iK == 65498 || (iL = l(od1Var)) < 0) {
                break;
            }
            if (this.d != 65505) {
                od1Var.k(iL);
            } else {
                this.a.b0(iL);
                od1Var.o(this.a.f(), 0, iL);
                if (i(this.a)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.b = pd1Var;
    }

    public final boolean i(op3 op3Var) {
        if (Objects.equals(op3Var.K(), "http://ns.adobe.com/xap/1.0/")) {
            return zh5.a(op3Var.K());
        }
        return false;
    }

    public final int k(od1 od1Var) {
        this.a.b0(2);
        od1Var.o(this.a.f(), 0, 2);
        return this.a.Y();
    }

    public final int l(od1 od1Var) {
        this.a.b0(2);
        od1Var.o(this.a.f(), 0, 2);
        return this.a.Y() - 2;
    }

    public final void m(od1 od1Var) {
        this.a.b0(2);
        od1Var.readFully(this.a.f(), 0, 2);
        int iY = this.a.Y();
        this.d = iY;
        if (iY == 65498) {
            if (this.f != -1) {
                this.c = 4;
                return;
            } else {
                g();
                return;
            }
        }
        if ((iY < 65488 || iY > 65497) && iY != 65281) {
            this.c = 1;
        }
    }

    public final void o(od1 od1Var) {
        this.e = l(od1Var);
        od1Var.m(2);
        this.c = 2;
    }

    public final void q() {
        j((w13) fw3.n(this.g));
        this.c = 5;
    }

    @Override // defpackage.nd1
    public void release() {
        l23 l23Var = this.j;
        if (l23Var != null) {
            l23Var.release();
        }
    }
}
