package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y93 implements w63 {
    public static final long b = wq1.a("declaringClass");
    public static final long c = wq1.a("name");

    public final Field a(long j, String str, String str2) {
        if ((j & xf2$d.SupportClassForName.mask) == 0) {
            he2.a("ClassForName not support");
            return null;
        }
        try {
            return c55.y(str2).getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            od2.a("method not found", e);
            return null;
        }
    }

    @Override // defpackage.w63
    public Object readArrayMappingJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Q2() != 2) {
            le2.a("not support input ", xf2Var.r0());
            return null;
        }
        String strE2 = xf2Var.E2();
        return a(j | xf2Var.b0().h(), xf2Var.E2(), strE2);
    }

    @Override // defpackage.w63
    public Object readArrayMappingObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (!xf2Var.P0()) {
            le2.a("not support input ", xf2Var.r0());
            return null;
        }
        String strE2 = xf2Var.E2();
        String strE3 = xf2Var.E2();
        if (xf2Var.O0()) {
            xf2Var.Q0();
            return a(xf2Var.b0().h() | j, strE3, strE2);
        }
        le2.a("not support input ", xf2Var.r0());
        return null;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return readObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        String strE2 = null;
        if (!xf2Var.c1()) {
            if (xf2Var.I0(j)) {
                return xf2Var.A0() ? readArrayMappingJSONBObject(xf2Var, type, obj, j) : readArrayMappingObject(xf2Var, type, obj, j);
            }
            le2.a("not support input ", xf2Var.r0());
            return null;
        }
        String strE3 = null;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 == b) {
                strE3 = xf2Var.E2();
            } else if (jK1 == c) {
                strE2 = xf2Var.E2();
            } else {
                xf2Var.P2();
            }
        }
        if (!xf2Var.A0()) {
            xf2Var.Q0();
        }
        return a(xf2Var.b0().h() | j, strE2, strE3);
    }
}
