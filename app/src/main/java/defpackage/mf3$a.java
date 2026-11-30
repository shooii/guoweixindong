package defpackage;

import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class mf3$a {
    public final yh3 a;
    public final Class b;
    public final long c;
    public final String d;
    public final uy2 e;
    public final Map f = new LinkedHashMap();
    public final boolean g;
    public int h;

    public mf3$a(yh3 yh3Var, Class cls, long j, String str, uy2 uy2Var, int i, boolean z) {
        this.a = yh3Var;
        this.b = cls;
        this.c = j;
        this.d = str;
        this.e = uy2Var;
        this.g = z;
        this.h = i;
    }

    public static /* synthetic */ void a(mf3$a mf3_a, int i, Type type) {
        mf3_a.i(i, type);
    }

    public static /* synthetic */ void b(mf3$a mf3_a, int i, Class cls) {
        mf3_a.h(i, cls);
    }

    public void c(long j, mi2 mi2Var) {
        this.e.y(22, k("CONTEXT_FEATURES"));
        this.e.q(j);
        this.e.l(127);
        this.e.l(9);
        this.e.l(148);
        this.e.n(154, mi2Var);
    }

    public void d(long j, mi2 mi2Var) {
        this.e.y(22, k("CONTEXT_FEATURES"));
        this.e.q(j);
        this.e.l(127);
        this.e.l(9);
        this.e.l(148);
        this.e.n(153, mi2Var);
    }

    public void e(long j, mi2 mi2Var, mi2 mi2Var2) {
        this.e.y(22, k("CONTEXT_FEATURES"));
        this.e.q(j);
        this.e.l(127);
        this.e.l(9);
        this.e.l(148);
        this.e.n(153, mi2Var2);
        this.e.n(167, mi2Var);
    }

    public void f(long j, int i) {
        this.e.y(22, k("CONTEXT_FEATURES"));
        this.e.q(j);
        this.e.l(127);
        this.e.l(9);
        this.e.l(148);
        this.e.y(54, i);
    }

    public void g() {
        mi2 mi2Var = new mi2();
        mi2 mi2Var2 = new mi2();
        this.e.y(25, 1);
        this.e.v(182, b0.J, "getFeatures", "()J", false);
        this.e.y(55, k("CONTEXT_FEATURES"));
        f(ig2$b.NotWriteDefaultValue.mask, j("WRITE_DEFAULT_VALUE"));
        this.e.y(21, j("WRITE_DEFAULT_VALUE"));
        this.e.n(153, mi2Var);
        this.e.l(3);
        this.e.y(54, j("WRITE_NULLS"));
        this.e.n(167, mi2Var2);
        this.e.o(mi2Var);
        f(ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask, j("WRITE_NULLS"));
        this.e.o(mi2Var2);
    }

    public final void h(int i, Class cls) {
        boolean zStartsWith = cls.getName().startsWith("java");
        uy2 uy2Var = this.e;
        if (zStartsWith) {
            uy2Var.r(cls);
            return;
        }
        uy2Var.y(25, 0);
        this.e.h(180, this.d, mf3.y(i), b0.L);
        this.e.h(180, b0.K, "fieldClass", "Ljava/lang/Class;");
    }

    public final void i(int i, Type type) {
        if ((type instanceof Class) && type.getTypeName().startsWith("java")) {
            this.e.r((Class) type);
            return;
        }
        this.e.y(25, 0);
        this.e.h(180, this.d, mf3.y(i), b0.L);
        this.e.h(180, b0.K, "fieldType", "Ljava/lang/reflect/Type;");
    }

    public int j(Object obj) {
        Integer numValueOf = (Integer) this.f.get(obj);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(this.h);
            this.f.put(obj, numValueOf);
            if (obj == Long.TYPE || obj == Double.TYPE) {
                this.h += 2;
            } else {
                this.h++;
            }
        }
        return numValueOf.intValue();
    }

    public int k(Object obj) {
        Integer numValueOf = (Integer) this.f.get(obj);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(this.h);
            this.f.put(obj, numValueOf);
            this.h += 2;
        }
        return numValueOf.intValue();
    }
}
