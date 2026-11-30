package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class r02 extends ug5 {
    public r02(vi0 vi0Var) {
        super(vi0Var);
    }

    private void q(qx0 qx0Var) {
        this.h.k.add(qx0Var);
        qx0Var.l.add(this.h);
    }

    @Override // defpackage.ug5, defpackage.mx0
    public void a(mx0 mx0Var) {
        kn knVar = (kn) this.b;
        int iR1 = knVar.r1();
        Iterator it = this.h.l.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = ((qx0) it.next()).g;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (iR1 == 0 || iR1 == 2) {
            this.h.d(i2 + knVar.s1());
        } else {
            this.h.d(i + knVar.s1());
        }
    }

    @Override // defpackage.ug5
    public void d() {
        vi0 vi0Var = this.b;
        if (vi0Var instanceof kn) {
            this.h.b = true;
            kn knVar = (kn) vi0Var;
            int iR1 = knVar.r1();
            boolean zQ1 = knVar.q1();
            int i = 0;
            if (iR1 == 0) {
                this.h.e = qx0$a.LEFT;
                while (i < knVar.M0) {
                    vi0 vi0Var2 = knVar.L0[i];
                    if (zQ1 || vi0Var2.T() != 8) {
                        qx0 qx0Var = vi0Var2.e.h;
                        qx0Var.k.add(this.h);
                        this.h.l.add(qx0Var);
                    }
                    i++;
                }
                q(this.b.e.h);
                q(this.b.e.i);
                return;
            }
            if (iR1 == 1) {
                this.h.e = qx0$a.RIGHT;
                while (i < knVar.M0) {
                    vi0 vi0Var3 = knVar.L0[i];
                    if (zQ1 || vi0Var3.T() != 8) {
                        qx0 qx0Var2 = vi0Var3.e.i;
                        qx0Var2.k.add(this.h);
                        this.h.l.add(qx0Var2);
                    }
                    i++;
                }
                q(this.b.e.h);
                q(this.b.e.i);
                return;
            }
            if (iR1 == 2) {
                this.h.e = qx0$a.TOP;
                while (i < knVar.M0) {
                    vi0 vi0Var4 = knVar.L0[i];
                    if (zQ1 || vi0Var4.T() != 8) {
                        qx0 qx0Var3 = vi0Var4.f.h;
                        qx0Var3.k.add(this.h);
                        this.h.l.add(qx0Var3);
                    }
                    i++;
                }
                q(this.b.f.h);
                q(this.b.f.i);
                return;
            }
            if (iR1 != 3) {
                return;
            }
            this.h.e = qx0$a.BOTTOM;
            while (i < knVar.M0) {
                vi0 vi0Var5 = knVar.L0[i];
                if (zQ1 || vi0Var5.T() != 8) {
                    qx0 qx0Var4 = vi0Var5.f.i;
                    qx0Var4.k.add(this.h);
                    this.h.l.add(qx0Var4);
                }
                i++;
            }
            q(this.b.f.h);
            q(this.b.f.i);
        }
    }

    @Override // defpackage.ug5
    public void e() {
        vi0 vi0Var = this.b;
        if (vi0Var instanceof kn) {
            int iR1 = ((kn) vi0Var).r1();
            if (iR1 == 0 || iR1 == 1) {
                this.b.i1(this.h.g);
            } else {
                this.b.j1(this.h.g);
            }
        }
    }

    @Override // defpackage.ug5
    public void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.ug5
    public boolean m() {
        return false;
    }
}
