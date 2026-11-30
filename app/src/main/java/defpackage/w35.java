package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class w35 implements v35 {
    public static volatile x35 e;
    public final hc0 a;
    public final hc0 b;
    public final ad4 c;
    public final u65 d;

    public w35(hc0 hc0Var, hc0 hc0Var2, ad4 ad4Var, u65 u65Var, lh5 lh5Var) {
        this.a = hc0Var;
        this.b = hc0Var2;
        this.c = ad4Var;
        this.d = u65Var;
        lh5Var.a();
    }

    public static w35 c() {
        x35 x35Var = e;
        if (x35Var != null) {
            return x35Var.b();
        }
        uk5.a("Not initialized!");
        return null;
    }

    public static Set d(sx0 sx0Var) {
        return sx0Var instanceof b81 ? Collections.unmodifiableSet(((b81) sx0Var).a()) : Collections.singleton(i81.b("proto"));
    }

    public static void f(Context context) {
        if (e == null) {
            synchronized (w35.class) {
                try {
                    if (e == null) {
                        e = ym0.e().a(context).build();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.v35
    public void a(ge4 ge4Var, z35 z35Var) {
        this.c.a(ge4Var.f().e(ge4Var.c().c()), b(ge4Var), z35Var);
    }

    public final q91 b(ge4 ge4Var) {
        return q91.a().i(this.a.a()).k(this.b.a()).j(ge4Var.g()).h(new c81(ge4Var.b(), ge4Var.d())).g(ge4Var.c().a()).d();
    }

    public u65 e() {
        return this.d;
    }

    public r35 g(sx0 sx0Var) {
        return new s35(d(sx0Var), q35.a().b(sx0Var.getName()).c(sx0Var.getExtras()).a(), this);
    }
}
