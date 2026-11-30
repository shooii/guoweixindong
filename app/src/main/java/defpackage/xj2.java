package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xj2 extends lf4 {
    public final boolean j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xj2(List list, vb5 vb5Var, List list2) {
        super(list, vb5Var, list2, null, null, null, 56, null);
        list.getClass();
        list2.getClass();
        this.j = true;
    }

    @Override // defpackage.lf4
    public boolean l() {
        return this.j;
    }

    public /* synthetic */ xj2(List list, vb5 vb5Var, List list2, int i, ts0 ts0Var) {
        this(list, (i & 2) != 0 ? null : vb5Var, (i & 4) != 0 ? hf0.k() : list2);
    }
}
