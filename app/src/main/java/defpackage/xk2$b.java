package defpackage;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xk2$b implements a64 {
    public final qt1 a;
    public final /* synthetic */ xk2 b;

    public xk2$b(xk2 xk2Var, qt1 qt1Var) {
        this.b = xk2Var;
        this.a = qt1Var;
    }

    @Override // defpackage.a64
    public Set a() {
        HashSet hashSet = new HashSet();
        b(this.a, hashSet);
        return hashSet;
    }

    public final void b(qt1 qt1Var, Set set) {
        List listS0 = qt1Var.s0();
        int size = listS0.size();
        for (int i = 0; i < size; i++) {
            ws1 ws1Var = (ws1) listS0.get(i);
            b(ws1Var.u(), set);
            x54 x54VarA = this.b.a(ws1Var.getLifecycle());
            if (x54VarA != null) {
                set.add(x54VarA);
            }
        }
    }
}
