package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class kd6 implements jr4 {
    public final /* synthetic */ ck6 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;

    public /* synthetic */ kd6(ck6 ck6Var, int i, int i2) {
        this.a = ck6Var;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.jr4
    public final kw4 then(Object obj) {
        return this.a.k(this.b, this.c, (List) obj);
    }
}
