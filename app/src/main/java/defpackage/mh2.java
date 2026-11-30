package defpackage;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mh2 implements f81 {
    public static final g63 e = jh2.b();
    public static final i85 f = kh2.b();
    public static final i85 g = lh2.b();
    public static final mh2$b h = new mh2$b(null);
    public final Map a = new HashMap();
    public final Map b = new HashMap();
    public g63 c = e;
    public boolean d = false;

    public mh2() {
        m(String.class, f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    public static /* synthetic */ Map b(mh2 mh2Var) {
        return mh2Var.a;
    }

    public static /* synthetic */ Map c(mh2 mh2Var) {
        return mh2Var.b;
    }

    public static /* synthetic */ g63 d(mh2 mh2Var) {
        return mh2Var.c;
    }

    public static /* synthetic */ boolean e(mh2 mh2Var) {
        return mh2Var.d;
    }

    public static /* synthetic */ void i(Object obj, h63 h63Var) {
        throw new k81("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    public static /* synthetic */ void j(String str, j85 j85Var) {
        j85Var.b(str);
    }

    public static /* synthetic */ void k(Boolean bool, j85 j85Var) {
        j85Var.c(bool.booleanValue());
    }

    @Override // defpackage.f81
    public /* bridge */ /* synthetic */ f81 a(Class cls, g63 g63Var) {
        return l(cls, g63Var);
    }

    public gn0 f() {
        return new mh2$a(this);
    }

    public mh2 g(di0 di0Var) {
        di0Var.a(this);
        return this;
    }

    public mh2 h(boolean z) {
        this.d = z;
        return this;
    }

    public mh2 l(Class cls, g63 g63Var) {
        this.a.put(cls, g63Var);
        this.b.remove(cls);
        return this;
    }

    public mh2 m(Class cls, i85 i85Var) {
        this.b.put(cls, i85Var);
        this.a.remove(cls);
        return this;
    }
}
