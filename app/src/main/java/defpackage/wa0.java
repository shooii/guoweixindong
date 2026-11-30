package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class wa0 implements uh2, ua0 {
    public static final wa0$a b = new wa0$a(null);
    public static final Map c;
    public final Class a;

    static {
        List listN = hf0.n(ev1.class, Function1.class, tv1.class, Function3.class, wv1.class, yv1.class, zv1.class, aw1.class, bw1.class, cw1.class, fv1.class, gv1.class, hv1.class, iv1.class, jv1.class, kv1.class, lv1.class, mv1.class, nv1.class, ov1.class, qv1.class, rv1.class, sv1.class);
        ArrayList arrayList = new ArrayList(if0.u(listN, 10));
        int i = 0;
        for (Object obj : listN) {
            int i2 = i + 1;
            if (i < 0) {
                hf0.t();
            }
            arrayList.add(q45.a((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        c = lr2.n(arrayList);
    }

    public wa0(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    public static final /* synthetic */ Map e() {
        return c;
    }

    @Override // defpackage.uh2
    public boolean a(Object obj) {
        return b.d(obj, b());
    }

    @Override // defpackage.ua0
    public Class b() {
        return this.a;
    }

    @Override // defpackage.uh2
    public String c() {
        return b.b(b());
    }

    @Override // defpackage.uh2
    public String d() {
        return b.c(b());
    }

    public boolean equals(Object obj) {
        return (obj instanceof wa0) && nc2.a(ph2.b(this), ph2.b((uh2) obj));
    }

    public int hashCode() {
        return ph2.b(this).hashCode();
    }

    public String toString() {
        return b() + " (Kotlin reflection is not available)";
    }
}
