package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dz1 extends ug5 {
    public dz1(vi0 vi0Var) {
        super(vi0Var);
        vi0Var.e.f();
        vi0Var.f.f();
        this.f = ((cz1) vi0Var).o1();
    }

    @Override // defpackage.ug5, defpackage.mx0
    public void a(mx0 mx0Var) {
        qx0 qx0Var = this.h;
        if (qx0Var.c && !qx0Var.j) {
            this.h.d((int) ((((qx0) qx0Var.l.get(0)).g * ((cz1) this.b).r1()) + 0.5f));
        }
    }

    @Override // defpackage.ug5
    public void d() {
        cz1 cz1Var = (cz1) this.b;
        int iP1 = cz1Var.p1();
        int iQ1 = cz1Var.q1();
        cz1Var.r1();
        if (cz1Var.o1() == 1) {
            if (iP1 != -1) {
                this.h.l.add(this.b.a0.e.h);
                this.b.a0.e.h.k.add(this.h);
                this.h.f = iP1;
            } else {
                qx0 qx0Var = this.h;
                if (iQ1 != -1) {
                    qx0Var.l.add(this.b.a0.e.i);
                    this.b.a0.e.i.k.add(this.h);
                    this.h.f = -iQ1;
                } else {
                    qx0Var.b = true;
                    qx0Var.l.add(this.b.a0.e.i);
                    this.b.a0.e.i.k.add(this.h);
                }
            }
            q(this.b.e.h);
            q(this.b.e.i);
            return;
        }
        if (iP1 != -1) {
            this.h.l.add(this.b.a0.f.h);
            this.b.a0.f.h.k.add(this.h);
            this.h.f = iP1;
        } else {
            qx0 qx0Var2 = this.h;
            if (iQ1 != -1) {
                qx0Var2.l.add(this.b.a0.f.i);
                this.b.a0.f.i.k.add(this.h);
                this.h.f = -iQ1;
            } else {
                qx0Var2.b = true;
                qx0Var2.l.add(this.b.a0.f.i);
                this.b.a0.f.i.k.add(this.h);
            }
        }
        q(this.b.f.h);
        q(this.b.f.i);
    }

    @Override // defpackage.ug5
    public void e() {
        int iO1 = ((cz1) this.b).o1();
        vi0 vi0Var = this.b;
        if (iO1 == 1) {
            vi0Var.i1(this.h.g);
        } else {
            vi0Var.j1(this.h.g);
        }
    }

    @Override // defpackage.ug5
    public void f() {
        this.h.c();
    }

    @Override // defpackage.ug5
    public boolean m() {
        return false;
    }

    public final void q(qx0 qx0Var) {
        this.h.k.add(qx0Var);
        qx0Var.l.add(this.h);
    }
}
