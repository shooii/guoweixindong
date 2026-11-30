package defpackage;

import com.huawei.hms.push.AttributionReporter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e37 implements g63 {
    public static final e37 a = new e37();
    public static final oi1 b;
    public static final oi1 c;
    public static final oi1 d;
    public static final oi1 e;
    public static final oi1 f;
    public static final oi1 g;
    public static final oi1 h;
    public static final oi1 i;
    public static final oi1 j;
    public static final oi1 k;
    public static final oi1 l;
    public static final oi1 m;
    public static final oi1 n;
    public static final oi1 o;

    static {
        oi1$b oi1_bA = oi1.a("appId");
        qd6 qd6Var = new qd6();
        qd6Var.a(1);
        b = oi1_bA.b(qd6Var.b()).a();
        oi1$b oi1_bA2 = oi1.a(AttributionReporter.APP_VERSION);
        qd6 qd6Var2 = new qd6();
        qd6Var2.a(2);
        c = oi1_bA2.b(qd6Var2.b()).a();
        oi1$b oi1_bA3 = oi1.a("firebaseProjectId");
        qd6 qd6Var3 = new qd6();
        qd6Var3.a(3);
        d = oi1_bA3.b(qd6Var3.b()).a();
        oi1$b oi1_bA4 = oi1.a("mlSdkVersion");
        qd6 qd6Var4 = new qd6();
        qd6Var4.a(4);
        e = oi1_bA4.b(qd6Var4.b()).a();
        oi1$b oi1_bA5 = oi1.a("tfliteSchemaVersion");
        qd6 qd6Var5 = new qd6();
        qd6Var5.a(5);
        f = oi1_bA5.b(qd6Var5.b()).a();
        oi1$b oi1_bA6 = oi1.a("gcmSenderId");
        qd6 qd6Var6 = new qd6();
        qd6Var6.a(6);
        g = oi1_bA6.b(qd6Var6.b()).a();
        oi1$b oi1_bA7 = oi1.a("apiKey");
        qd6 qd6Var7 = new qd6();
        qd6Var7.a(7);
        h = oi1_bA7.b(qd6Var7.b()).a();
        oi1$b oi1_bA8 = oi1.a("languages");
        qd6 qd6Var8 = new qd6();
        qd6Var8.a(8);
        i = oi1_bA8.b(qd6Var8.b()).a();
        oi1$b oi1_bA9 = oi1.a("mlSdkInstanceId");
        qd6 qd6Var9 = new qd6();
        qd6Var9.a(9);
        j = oi1_bA9.b(qd6Var9.b()).a();
        oi1$b oi1_bA10 = oi1.a("isClearcutClient");
        qd6 qd6Var10 = new qd6();
        qd6Var10.a(10);
        k = oi1_bA10.b(qd6Var10.b()).a();
        oi1$b oi1_bA11 = oi1.a("isStandaloneMlkit");
        qd6 qd6Var11 = new qd6();
        qd6Var11.a(11);
        l = oi1_bA11.b(qd6Var11.b()).a();
        oi1$b oi1_bA12 = oi1.a("isJsonLogging");
        qd6 qd6Var12 = new qd6();
        qd6Var12.a(12);
        m = oi1_bA12.b(qd6Var12.b()).a();
        oi1$b oi1_bA13 = oi1.a("buildLevel");
        qd6 qd6Var13 = new qd6();
        qd6Var13.a(13);
        n = oi1_bA13.b(qd6Var13.b()).a();
        oi1$b oi1_bA14 = oi1.a("optionalModuleVersion");
        qd6 qd6Var14 = new qd6();
        qd6Var14.a(14);
        o = oi1_bA14.b(qd6Var14.b()).a();
    }

    @Override // defpackage.d81
    public final /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
        xc7 xc7Var = (xc7) obj;
        h63 h63Var = (h63) obj2;
        h63Var.a(b, xc7Var.g());
        h63Var.a(c, xc7Var.h());
        h63Var.a(d, (Object) null);
        h63Var.a(e, xc7Var.j());
        h63Var.a(f, xc7Var.k());
        h63Var.a(g, (Object) null);
        h63Var.a(h, (Object) null);
        h63Var.a(i, xc7Var.a());
        h63Var.a(j, xc7Var.i());
        h63Var.a(k, xc7Var.b());
        h63Var.a(l, xc7Var.d());
        h63Var.a(m, xc7Var.c());
        h63Var.a(n, xc7Var.e());
        h63Var.a(o, xc7Var.f());
    }
}
