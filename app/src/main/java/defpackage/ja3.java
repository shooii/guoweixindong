package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ja3 extends gd3 {
    public static final ja3 d = new ja3(null);
    public static final long e = wq1.a("[S");
    public final Function c;

    public ja3(Function function) {
        super(short[].class);
        this.c = function;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        short sShortValue;
        short[] sArr = new short[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            if (obj == null) {
                sShortValue = 0;
            } else if (obj instanceof Number) {
                sShortValue = ((Number) obj).shortValue();
            } else {
                Function functionT = ce2.i().t(obj.getClass(), Short.TYPE);
                if (functionT == null) {
                    le2.a("can not cast to short ", obj.getClass());
                    return null;
                }
                sShortValue = ((Short) functionT.apply(obj)).shortValue();
            }
            sArr[i] = sShortValue;
            i++;
        }
        Function function = this.c;
        return function != null ? function.apply(sArr) : sArr;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110)) {
            long jG2 = xf2Var.G2();
            if (jG2 != e && jG2 != ia3.d) {
                le2.a("not support autoType : ", xf2Var.m0());
                return null;
            }
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        short[] sArr = new short[iQ2];
        for (int i = 0; i < iQ2; i++) {
            sArr[i] = (short) xf2Var.T1();
        }
        Function function = this.c;
        return function != null ? function.apply(sArr) : sArr;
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
        short[] sArrCopyOf = new short[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - sArrCopyOf.length > 0) {
                int length = sArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                sArrCopyOf = Arrays.copyOf(sArrCopyOf, i3);
            }
            sArrCopyOf[i] = (short) xf2Var.T1();
            i = i2;
        }
        xf2Var.Q0();
        short[] sArrCopyOf2 = Arrays.copyOf(sArrCopyOf, i);
        Function function = this.c;
        return function != null ? function.apply(sArrCopyOf2) : sArrCopyOf2;
    }
}
