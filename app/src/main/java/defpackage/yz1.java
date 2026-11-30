package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yz1 implements nd1 {
    public pd1 b;
    public w13 c;
    public od1 d;
    public im4 e;
    public l23 f;
    public int h;
    public long i;
    public int j;
    public final op3 a = new op3(16);
    public long k = -1;
    public int g = 0;

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        if (j != 0) {
            if (this.g == 3) {
                ((l23) fw3.n(this.f)).a(j, j2);
                return;
            }
            return;
        }
        this.g = 0;
        this.j = 0;
        this.k = -1L;
        l23 l23Var = this.f;
        if (l23Var != null) {
            l23Var.release();
            this.f = null;
        }
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        while (true) {
            int i = this.g;
            if (i != 0) {
                if (i == 1) {
                    j(od1Var);
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            return k(od1Var, xv3Var);
                        }
                        if (i == 4) {
                            return -1;
                        }
                        mq5.a();
                        return 0;
                    }
                    l(od1Var);
                }
            } else if (!i(od1Var)) {
                g();
                return -1;
            }
        }
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        return a02.a(od1Var, true);
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.b = pd1Var;
    }

    public final void g() {
        ((pd1) fw3.n(this.b)).m();
        this.b.j(new xd4$b(-9223372036854775807L));
        this.g = 4;
    }

    public final void h(w13 w13Var) {
        ((pd1) fw3.n(this.b)).q(DataUtil.SIZE_1K, 4).g(new zr1$b().W("image/heic").r0(new wx2(w13Var)).P());
    }

    public final boolean i(od1 od1Var) {
        if (this.j == 0) {
            if (!od1Var.h(this.a.f(), 0, 8, true)) {
                return false;
            }
            this.j = 8;
            this.a.f0(0);
            this.i = this.a.S();
            this.h = this.a.z();
        }
        if (this.i == 1) {
            od1Var.readFully(this.a.f(), 8, 8);
            this.j += 8;
            this.i = this.a.X();
        }
        if (this.h == 1836086884) {
            long position = od1Var.getPosition();
            this.k = position;
            int i = this.j;
            w13 w13Var = new w13(0L, position - ((long) i), -9223372036854775807L, position, this.i - ((long) i));
            this.c = w13Var;
            h(w13Var);
            this.g = 2;
        } else {
            this.g = 1;
        }
        return true;
    }

    public final void j(od1 od1Var) {
        od1Var.m((int) (this.i - ((long) this.j)));
        this.j = 0;
        this.g = 0;
    }

    public final int k(od1 od1Var, xv3 xv3Var) {
        if (this.e == null || od1Var != this.d) {
            this.d = od1Var;
            this.e = new im4(od1Var, this.k);
        }
        int iB = ((l23) fw3.n(this.f)).b(this.e, xv3Var);
        if (iB == 1) {
            xv3Var.a += this.k;
        }
        return iB;
    }

    public final void l(od1 od1Var) {
        if (this.f == null) {
            this.f = new l23(eq4$a.a, 8);
        }
        im4 im4Var = new im4(od1Var, this.k);
        this.e = im4Var;
        if (!this.f.c(im4Var)) {
            g();
        } else {
            this.f.f(new jm4(this.k, (pd1) fw3.n(this.b)));
            this.g = 3;
        }
    }

    @Override // defpackage.nd1
    public void release() {
        l23 l23Var = this.f;
        if (l23Var != null) {
            l23Var.release();
            this.f = null;
        }
    }
}
