package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kn4 implements j75$b {
    public final g33 a;

    public kn4(g33 g33Var) {
        this.a = g33Var;
        Class cls = (Class) g33Var.b(gw4.y, null);
        if (cls != null && !cls.equals(jn4.class)) {
            jm0.a("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        d(k75$b.STREAM_SHARING);
        e(jn4.class);
    }

    @Override // defpackage.hd1
    public d33 a() {
        return this.a;
    }

    @Override // defpackage.j75$b
    public /* bridge */ /* synthetic */ j75 b() {
        return c();
    }

    public ln4 c() {
        return new ln4(ln3.g0(this.a));
    }

    public kn4 d(k75$b k75_b) {
        a().I(j75.J, k75_b);
        return this;
    }

    public kn4 e(Class cls) {
        a().I(gw4.y, cls);
        if (a().b(gw4.x, null) == null) {
            f(cls.getCanonicalName() + "-" + UUID.randomUUID());
        }
        return this;
    }

    public kn4 f(String str) {
        a().I(gw4.x, str);
        return this;
    }

    public kn4() {
        this(g33.h0());
    }
}
