package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yg2$a implements w63 {
    public static final long h = wq1.a("zoneId");
    public final Class b;
    public final Class c;
    public final Class d;
    public final Function e;
    public final Function f;
    public final Object g;

    public yg2$a(Class cls) {
        this.b = cls;
        ClassLoader classLoader = cls.getClassLoader();
        try {
            Class<?> clsLoadClass = classLoader.loadClass("org.joda.time.chrono.GregorianChronology");
            this.c = clsLoadClass;
            Class<?> clsLoadClass2 = classLoader.loadClass("org.joda.time.DateTimeZone");
            this.d = clsLoadClass2;
            this.g = clsLoadClass.getMethod("getInstanceUTC", null).invoke(null, null);
            this.e = ri2.d(clsLoadClass2.getMethod("forID", String.class));
            this.f = ri2.d(clsLoadClass.getMethod("getInstance", clsLoadClass2));
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            od2.a("create ChronologyReader error", e);
            throw null;
        }
    }

    @Override // defpackage.w63
    public Class getObjectClass() {
        return this.b;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        xf2Var.c1();
        Integer numValueOf = null;
        String strE2 = null;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 == 8244232525129275563L) {
                numValueOf = Integer.valueOf(xf2Var.T1());
            } else {
                if (jK1 != h) {
                    he2.a(xf2Var.s0("not support fieldName " + xf2Var.c0()));
                    return null;
                }
                strE2 = xf2Var.E2();
            }
        }
        if (numValueOf != null) {
            he2.a(xf2Var.s0("not support"));
            return null;
        }
        if ("UTC".equals(strE2)) {
            return this.g;
        }
        return this.f.apply(this.e.apply(strE2));
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        throw new ae2(xf2Var.s0("not support"));
    }
}
