package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cg0$b extends cg0$e {
    public final /* synthetic */ cg0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cg0$b(cg0 cg0Var) {
        super(cg0Var, null);
        this.e = cg0Var;
    }

    @Override // defpackage.cg0$e
    public /* bridge */ /* synthetic */ Object b(int i) {
        return d(i);
    }

    public Map$Entry d(int i) {
        return new cg0$g(this.e, i);
    }
}
