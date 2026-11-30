package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u93 extends gd3 {
    public static final u93 c = new u93();
    public static final long d = wq1.a("[Double");

    public u93() {
        super(Double[].class);
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Double[] dArr = new Double[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            Double dValueOf = null;
            if (obj != null) {
                if (obj instanceof Number) {
                    dValueOf = Double.valueOf(((Number) obj).doubleValue());
                } else {
                    Function functionT = ce2.i().t(obj.getClass(), Double.class);
                    if (functionT == null) {
                        le2.a("can not cast to Double ", obj.getClass());
                        return null;
                    }
                    dValueOf = (Double) functionT.apply(obj);
                }
            }
            dArr[i] = dValueOf;
            i++;
        }
        return dArr;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110) && xf2Var.G2() != d) {
            le2.a("not support autoType : ", xf2Var.m0());
            return null;
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        Double[] dArr = new Double[iQ2];
        for (int i = 0; i < iQ2; i++) {
            dArr[i] = xf2Var.H1();
        }
        return dArr;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Q1()) {
            return null;
        }
        if (!xf2Var.P0()) {
            if (!xf2Var.F0()) {
                he2.a(xf2Var.s0("TODO"));
                return null;
            }
            String strE2 = xf2Var.E2();
            if (strE2.isEmpty()) {
                return null;
            }
            he2.a(xf2Var.s0("not support input ".concat(strE2)));
            return null;
        }
        Double[] dArr = new Double[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - dArr.length > 0) {
                int length = dArr.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                dArr = (Double[]) Arrays.copyOf(dArr, i3);
            }
            dArr[i] = xf2Var.H1();
            i = i2;
        }
        xf2Var.Q0();
        return Arrays.copyOf(dArr, i);
    }
}
