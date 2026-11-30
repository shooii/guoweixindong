package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ia3 extends gd3 {
    public static final ia3 c = new ia3();
    public static final long d = wq1.a("[Short");

    public ia3() {
        super(Short[].class);
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Short[] shArr = new Short[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            Short shValueOf = null;
            if (obj != null) {
                if (obj instanceof Number) {
                    shValueOf = Short.valueOf(((Number) obj).shortValue());
                } else {
                    Function functionT = ce2.i().t(obj.getClass(), Short.class);
                    if (functionT == null) {
                        le2.a("can not cast to Short ", obj.getClass());
                        return null;
                    }
                    shValueOf = (Short) functionT.apply(obj);
                }
            }
            shArr[i] = shValueOf;
            i++;
        }
        return shArr;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110)) {
            long jG2 = xf2Var.G2();
            if (jG2 != d && jG2 != ja3.e) {
                he2.a(xf2Var.s0("not support type " + xf2Var.m0()));
                return null;
            }
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        Short[] shArr = new Short[iQ2];
        for (int i = 0; i < iQ2; i++) {
            Integer numS1 = xf2Var.S1();
            shArr[i] = numS1 == null ? null : Short.valueOf(numS1.shortValue());
        }
        return shArr;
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
        Short[] shArr = new Short[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - shArr.length > 0) {
                int length = shArr.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                shArr = (Short[]) Arrays.copyOf(shArr, i3);
            }
            Integer numS1 = xf2Var.S1();
            shArr[i] = Short.valueOf(numS1 == null ? (short) 0 : numS1.shortValue());
            i = i2;
        }
        xf2Var.Q0();
        return Arrays.copyOf(shArr, i);
    }
}
