package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fu6 implements g63 {
    public static final fu6 a = new fu6();
    public static final oi1 b;
    public static final oi1 c;
    public static final oi1 d;
    public static final oi1 e;
    public static final oi1 f;
    public static final oi1 g;

    static {
        oi1$b oi1_bA = oi1.a("maxMs");
        qd6 qd6Var = new qd6();
        qd6Var.a(1);
        b = oi1_bA.b(qd6Var.b()).a();
        oi1$b oi1_bA2 = oi1.a("minMs");
        qd6 qd6Var2 = new qd6();
        qd6Var2.a(2);
        c = oi1_bA2.b(qd6Var2.b()).a();
        oi1$b oi1_bA3 = oi1.a("avgMs");
        qd6 qd6Var3 = new qd6();
        qd6Var3.a(3);
        d = oi1_bA3.b(qd6Var3.b()).a();
        oi1$b oi1_bA4 = oi1.a("firstQuartileMs");
        qd6 qd6Var4 = new qd6();
        qd6Var4.a(4);
        e = oi1_bA4.b(qd6Var4.b()).a();
        oi1$b oi1_bA5 = oi1.a("medianMs");
        qd6 qd6Var5 = new qd6();
        qd6Var5.a(5);
        f = oi1_bA5.b(qd6Var5.b()).a();
        oi1$b oi1_bA6 = oi1.a("thirdQuartileMs");
        qd6 qd6Var6 = new qd6();
        qd6Var6.a(6);
        g = oi1_bA6.b(qd6Var6.b()).a();
    }

    @Override // defpackage.d81
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        o57 o57Var = (o57) obj;
        h63 h63Var = (h63) obj2;
        h63Var.a(b, o57Var.c());
        h63Var.a(c, o57Var.e());
        h63Var.a(d, o57Var.a());
        h63Var.a(e, o57Var.b());
        h63Var.a(f, o57Var.d());
        h63Var.a(g, o57Var.f());
    }
}
