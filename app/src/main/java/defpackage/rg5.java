package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class rg5 extends vi0 {
    public ArrayList L0 = new ArrayList();

    public void b(vi0 vi0Var) {
        this.L0.add(vi0Var);
        if (vi0Var.I() != null) {
            ((rg5) vi0Var.I()).p1(vi0Var);
        }
        vi0Var.Y0(this);
    }

    public ArrayList n1() {
        return this.L0;
    }

    public abstract void o1();

    public void p1(vi0 vi0Var) {
        this.L0.remove(vi0Var);
        vi0Var.r0();
    }

    public void q1() {
        this.L0.clear();
    }

    @Override // defpackage.vi0
    public void r0() {
        this.L0.clear();
        super.r0();
    }

    @Override // defpackage.vi0
    public void t0(iv ivVar) {
        super.t0(ivVar);
        int size = this.L0.size();
        for (int i = 0; i < size; i++) {
            ((vi0) this.L0.get(i)).t0(ivVar);
        }
    }
}
