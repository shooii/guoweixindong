package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lc3 implements w63 {
    public static final long b = wq1.a("declaringClass");
    public static final long c = wq1.a("name");
    public static final long d = wq1.a("parameterTypes");

    public final Method a(long j, String str, String str2, List list) {
        Class<?>[] clsArr;
        if ((j & xf2$d.SupportClassForName.mask) == 0) {
            he2.a("ClassForName not support");
            return null;
        }
        Class clsY = c55.y(str2);
        if (list == null) {
            clsArr = new Class[0];
        } else {
            Class<?>[] clsArr2 = new Class[list.size()];
            for (int i = 0; i < list.size(); i++) {
                clsArr2[i] = c55.y((String) list.get(i));
            }
            clsArr = clsArr2;
        }
        try {
            return clsY.getDeclaredMethod(str, clsArr);
        } catch (NoSuchMethodException e) {
            od2.a("method not found", e);
            return null;
        }
    }

    public Method b(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Q2() != 3) {
            le2.a("not support input ", xf2Var.r0());
            return null;
        }
        String strE2 = xf2Var.E2();
        return a(xf2Var.b0().h() | j, xf2Var.E2(), strE2, xf2Var.y1(String.class));
    }

    public Method c(xf2 xf2Var, Type type, Object obj, long j) {
        if (!xf2Var.P0()) {
            le2.a("not support input ", xf2Var.r0());
            return null;
        }
        String strE2 = xf2Var.E2();
        String strE3 = xf2Var.E2();
        List listY1 = xf2Var.y1(String.class);
        if (xf2Var.O0()) {
            xf2Var.Q0();
            return a(xf2Var.b0().h() | j, strE3, strE2, listY1);
        }
        le2.a("not support input ", xf2Var.r0());
        return null;
    }

    public Method d(xf2 xf2Var, Type type, Object obj, long j) {
        return e(xf2Var, type, obj, j);
    }

    public Method e(xf2 xf2Var, Type type, Object obj, long j) {
        String strE2 = null;
        if (!xf2Var.c1()) {
            if (xf2Var.I0(j)) {
                return xf2Var.A0() ? b(xf2Var, type, obj, j) : c(xf2Var, type, obj, j);
            }
            le2.a("not support input ", xf2Var.r0());
            return null;
        }
        String strE3 = null;
        List listY1 = null;
        while (!xf2Var.b1()) {
            long jK1 = xf2Var.K1();
            if (jK1 == b) {
                strE2 = xf2Var.E2();
            } else if (jK1 == c) {
                strE3 = xf2Var.E2();
            } else if (jK1 == d) {
                listY1 = xf2Var.y1(String.class);
            } else {
                xf2Var.P2();
            }
        }
        if (!xf2Var.A0()) {
            xf2Var.Q0();
        }
        return a(xf2Var.b0().h() | j, strE3, strE2, listY1);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readArrayMappingJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return b(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return d(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        return e(xf2Var, type, obj, j);
    }
}
