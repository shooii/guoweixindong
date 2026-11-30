package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class nn implements pn0 {
    public final boolean a;
    public final ArrayList b = new ArrayList(1);
    public int c;
    public un0 d;

    public nn(boolean z) {
        this.a = z;
    }

    @Override // defpackage.pn0
    public final void i(s25 s25Var) {
        fw3.n(s25Var);
        if (this.b.contains(s25Var)) {
            return;
        }
        this.b.add(s25Var);
        this.c++;
    }

    public final void p(int i) {
        un0 un0Var = (un0) f85.h(this.d);
        for (int i2 = 0; i2 < this.c; i2++) {
            ((s25) this.b.get(i2)).b(this, un0Var, this.a, i);
        }
    }

    public final void q() {
        un0 un0Var = (un0) f85.h(this.d);
        for (int i = 0; i < this.c; i++) {
            ((s25) this.b.get(i)).d(this, un0Var, this.a);
        }
        this.d = null;
    }

    public final void r(un0 un0Var) {
        for (int i = 0; i < this.c; i++) {
            ((s25) this.b.get(i)).a(this, un0Var, this.a);
        }
    }

    public final void s(un0 un0Var) {
        this.d = un0Var;
        for (int i = 0; i < this.c; i++) {
            ((s25) this.b.get(i)).e(this, un0Var, this.a);
        }
    }
}
