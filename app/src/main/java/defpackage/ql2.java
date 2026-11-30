package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.p$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ql2 implements fl {
    public final p a;
    public final int b;

    public ql2(int i, p pVar) {
        this.b = i;
        this.a = pVar;
    }

    public static fl a(int i, int i2, op3 op3Var) {
        switch (i) {
            case 1718776947:
                return bn4.d(i2, op3Var);
            case 1751742049:
                return hl.b(op3Var);
            case 1752331379:
                return il.c(op3Var);
            case 1852994675:
                return en4.a(op3Var);
            default:
                return null;
        }
    }

    public static ql2 c(int i, op3 op3Var) {
        p$a p_a = new p$a();
        int iJ = op3Var.j();
        int iB = -2;
        while (op3Var.a() > 8) {
            int iD = op3Var.D();
            int iG = op3Var.g() + op3Var.D();
            op3Var.e0(iG);
            fl flVarC = iD == 1414744396 ? c(op3Var.D(), op3Var) : a(iD, iB, op3Var);
            if (flVarC != null) {
                if (flVarC.getType() == 1752331379) {
                    iB = ((il) flVarC).b();
                }
                p_a.j(flVarC);
            }
            op3Var.f0(iG);
            op3Var.e0(iJ);
        }
        return new ql2(i, p_a.n());
    }

    public fl b(Class cls) {
        e65 it = this.a.iterator();
        while (it.hasNext()) {
            fl flVar = (fl) it.next();
            if (flVar.getClass() == cls) {
                return flVar;
            }
        }
        return null;
    }

    @Override // defpackage.fl
    public int getType() {
        return this.b;
    }
}
