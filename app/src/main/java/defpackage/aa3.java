package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class aa3 extends gd3 {
    public static final aa3 c = new aa3();
    public static final long d = wq1.a("[Float");

    public aa3() {
        super(Float[].class);
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Float[] fArr = new Float[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            Float fValueOf = null;
            if (obj != null) {
                if (obj instanceof Number) {
                    fValueOf = Float.valueOf(((Number) obj).floatValue());
                } else {
                    Function functionT = ce2.i().t(obj.getClass(), Float.class);
                    if (functionT == null) {
                        le2.a("can not cast to Float ", obj.getClass());
                        return null;
                    }
                    fValueOf = (Float) functionT.apply(obj);
                }
            }
            fArr[i] = fValueOf;
            i++;
        }
        return fArr;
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
        Float[] fArr = new Float[iQ2];
        for (int i = 0; i < iQ2; i++) {
            fArr[i] = xf2Var.N1();
        }
        return fArr;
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
        Float[] fArr = new Float[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - fArr.length > 0) {
                int length = fArr.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                fArr = (Float[]) Arrays.copyOf(fArr, i3);
            }
            fArr[i] = xf2Var.N1();
            i = i2;
        }
        xf2Var.Q0();
        return Arrays.copyOf(fArr, i);
    }
}
