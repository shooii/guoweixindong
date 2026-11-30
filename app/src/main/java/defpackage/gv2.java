package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class gv2 implements wj0 {
    public final /* synthetic */ jv2$a a;
    public final /* synthetic */ om2 b;
    public final /* synthetic */ gu2 c;
    public final /* synthetic */ IOException d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ gv2(jv2$a jv2_a, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z) {
        this.a = jv2_a;
        this.b = om2Var;
        this.c = gu2Var;
        this.d = iOException;
        this.e = z;
    }

    @Override // defpackage.wj0
    public final void accept(Object obj) {
        jv2$a.b(this.a, this.b, this.c, this.d, this.e, (jv2) obj);
    }
}
