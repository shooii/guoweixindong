package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ll6 implements g63 {
    public static final ll6 a = new ll6();
    public static final oi1 b;
    public static final oi1 c;
    public static final oi1 d;

    static {
        oi1$b oi1_bA = oi1.a("logEventKey");
        qd6 qd6Var = new qd6();
        qd6Var.a(1);
        b = oi1_bA.b(qd6Var.b()).a();
        oi1$b oi1_bA2 = oi1.a("eventCount");
        qd6 qd6Var2 = new qd6();
        qd6Var2.a(2);
        c = oi1_bA2.b(qd6Var2.b()).a();
        oi1$b oi1_bA3 = oi1.a("inferenceDurationStats");
        qd6 qd6Var3 = new qd6();
        qd6Var3.a(3);
        d = oi1_bA3.b(qd6Var3.b()).a();
    }

    @Override // defpackage.d81
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        zf6 zf6Var = (zf6) obj;
        h63 h63Var = (h63) obj2;
        h63Var.a(b, zf6Var.a());
        h63Var.a(c, zf6Var.c());
        h63Var.a(d, zf6Var.b());
    }
}
