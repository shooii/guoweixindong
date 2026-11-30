package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class nc4$a implements xi3 {
    public final hi3 b;
    public final /* synthetic */ zc4 e;
    public final /* synthetic */ nc4 f;
    public final vv1 a = nc4.a();
    public final vv1 c = new nc4$a$a(this);
    public final vv1 d = new nc4$a$b(this);

    public nc4$a(nc4 nc4Var, zc4 zc4Var) {
        this.f = nc4Var;
        this.e = zc4Var;
        this.b = hi3.o(10L, TimeUnit.SECONDS, zc4Var);
    }
}
