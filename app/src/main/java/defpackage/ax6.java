package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ax6 implements g63 {
    public static final ax6 a = new ax6();
    public static final oi1 b;
    public static final oi1 c;
    public static final oi1 d;
    public static final oi1 e;
    public static final oi1 f;

    static {
        oi1$b oi1_bA = oi1.a("inferenceCommonLogEvent");
        qd6 qd6Var = new qd6();
        qd6Var.a(1);
        b = oi1_bA.b(qd6Var.b()).a();
        oi1$b oi1_bA2 = oi1.a("options");
        qd6 qd6Var2 = new qd6();
        qd6Var2.a(2);
        c = oi1_bA2.b(qd6Var2.b()).a();
        oi1$b oi1_bA3 = oi1.a("detectedBarcodeFormats");
        qd6 qd6Var3 = new qd6();
        qd6Var3.a(3);
        d = oi1_bA3.b(qd6Var3.b()).a();
        oi1$b oi1_bA4 = oi1.a("detectedBarcodeValueTypes");
        qd6 qd6Var4 = new qd6();
        qd6Var4.a(4);
        e = oi1_bA4.b(qd6Var4.b()).a();
        oi1$b oi1_bA5 = oi1.a("imageInfo");
        qd6 qd6Var5 = new qd6();
        qd6Var5.a(5);
        f = oi1_bA5.b(qd6Var5.b()).a();
    }

    @Override // defpackage.d81
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        m77 m77Var = (m77) obj;
        h63 h63Var = (h63) obj2;
        h63Var.a(b, m77Var.d());
        h63Var.a(c, m77Var.e());
        h63Var.a(d, m77Var.a());
        h63Var.a(e, m77Var.b());
        h63Var.a(f, m77Var.c());
    }
}
