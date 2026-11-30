package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class k41 implements he4, l41 {
    public final he4 a;
    public final int b;

    public k41(he4 he4Var, int i) {
        he4Var.getClass();
        this.a = he4Var;
        this.b = i;
        if (i >= 0) {
            return;
        }
        av.a("count must be non-negative, but was ", i, 46);
        throw null;
    }

    public static final /* synthetic */ int b(k41 k41Var) {
        return k41Var.b;
    }

    public static final /* synthetic */ he4 c(k41 k41Var) {
        return k41Var.a;
    }

    @Override // defpackage.l41
    public he4 a(int i) {
        int i2 = this.b + i;
        return i2 < 0 ? new k41(this, i) : new k41(this.a, i2);
    }

    @Override // defpackage.he4
    public Iterator iterator() {
        return new k41$a(this);
    }
}
