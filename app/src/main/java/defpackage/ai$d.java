package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ai$d implements g63 {
    public static final ai$d a = new ai$d();
    public static final oi1 b = oi1.d("eventTimeMs");
    public static final oi1 c = oi1.d("eventCode");
    public static final oi1 d = oi1.d("eventUptimeMs");
    public static final oi1 e = oi1.d("sourceExtension");
    public static final oi1 f = oi1.d("sourceExtensionJsonProto3");
    public static final oi1 g = oi1.d("timezoneOffsetSeconds");
    public static final oi1 h = oi1.d("networkConnectionInfo");

    public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        b((on2) obj, (h63) obj2);
    }

    public void b(on2 on2Var, h63 h63Var) {
        h63Var.d(b, on2Var.c());
        h63Var.a(c, on2Var.b());
        h63Var.d(d, on2Var.d());
        h63Var.a(e, on2Var.f());
        h63Var.a(f, on2Var.g());
        h63Var.d(g, on2Var.h());
        h63Var.a(h, on2Var.e());
    }
}
