package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ai$e implements g63 {
    public static final ai$e a = new ai$e();
    public static final oi1 b = oi1.d("requestTimeMs");
    public static final oi1 c = oi1.d("requestUptimeMs");
    public static final oi1 d = oi1.d("clientInfo");
    public static final oi1 e = oi1.d("logSource");
    public static final oi1 f = oi1.d("logSourceName");
    public static final oi1 g = oi1.d("logEvent");
    public static final oi1 h = oi1.d("qosTier");

    public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        b((qn2) obj, (h63) obj2);
    }

    public void b(qn2 qn2Var, h63 h63Var) {
        h63Var.d(b, qn2Var.g());
        h63Var.d(c, qn2Var.h());
        h63Var.a(d, qn2Var.b());
        h63Var.a(e, qn2Var.d());
        h63Var.a(f, qn2Var.e());
        h63Var.a(g, qn2Var.c());
        h63Var.a(h, qn2Var.f());
    }
}
