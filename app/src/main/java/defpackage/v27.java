package defpackage;

import com.umeng.analytics.pro.cl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v27 implements g63 {
    public static final v27 a = new v27();
    public static final oi1 b;
    public static final oi1 c;
    public static final oi1 d;
    public static final oi1 e;
    public static final oi1 f;
    public static final oi1 g;

    static {
        oi1$b oi1_bA = oi1.a(cl.p);
        qd6 qd6Var = new qd6();
        qd6Var.a(1);
        b = oi1_bA.b(qd6Var.b()).a();
        oi1$b oi1_bA2 = oi1.a("sessionId");
        qd6 qd6Var2 = new qd6();
        qd6Var2.a(2);
        c = oi1_bA2.b(qd6Var2.b()).a();
        oi1$b oi1_bA3 = oi1.a("startZoomLevel");
        qd6 qd6Var3 = new qd6();
        qd6Var3.a(3);
        d = oi1_bA3.b(qd6Var3.b()).a();
        oi1$b oi1_bA4 = oi1.a("endZoomLevel");
        qd6 qd6Var4 = new qd6();
        qd6Var4.a(4);
        e = oi1_bA4.b(qd6Var4.b()).a();
        oi1$b oi1_bA5 = oi1.a("durationMs");
        qd6 qd6Var5 = new qd6();
        qd6Var5.a(5);
        f = oi1_bA5.b(qd6Var5.b()).a();
        oi1$b oi1_bA6 = oi1.a("predictedArea");
        qd6 qd6Var6 = new qd6();
        qd6Var6.a(6);
        g = oi1_bA6.b(qd6Var6.b()).a();
    }

    @Override // defpackage.d81
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        fc7 fc7Var = (fc7) obj;
        h63 h63Var = (h63) obj2;
        h63Var.a(b, fc7Var.e());
        h63Var.a(c, fc7Var.f());
        h63Var.a(d, fc7Var.c());
        h63Var.a(e, fc7Var.b());
        h63Var.a(f, fc7Var.d());
        h63Var.a(g, fc7Var.a());
    }
}
