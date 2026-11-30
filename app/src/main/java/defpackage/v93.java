package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v93 extends gd3 {
    public static final v93 d = new v93(null);
    public static final long e = wq1.a("[D");
    public final Function c;

    public v93(Function function) {
        super(double[].class);
        this.c = function;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        double dDoubleValue;
        double[] dArr = new double[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            if (obj == null) {
                dDoubleValue = 0.0d;
            } else if (obj instanceof Number) {
                dDoubleValue = ((Number) obj).doubleValue();
            } else {
                Function functionT = ce2.i().t(obj.getClass(), Double.TYPE);
                if (functionT == null) {
                    le2.a("can not cast to double ", obj.getClass());
                    return null;
                }
                dDoubleValue = ((Double) functionT.apply(obj)).doubleValue();
            }
            dArr[i] = dDoubleValue;
            i++;
        }
        Function function = this.c;
        return function != null ? function.apply(dArr) : dArr;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110) && xf2Var.G2() != e) {
            le2.a("not support autoType : ", xf2Var.m0());
            return null;
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        double[] dArr = new double[iQ2];
        for (int i = 0; i < iQ2; i++) {
            dArr[i] = xf2Var.I1();
        }
        Function function = this.c;
        return function != null ? function.apply(dArr) : dArr;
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
        double[] dArrCopyOf = new double[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - dArrCopyOf.length > 0) {
                int length = dArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                dArrCopyOf = Arrays.copyOf(dArrCopyOf, i3);
            }
            dArrCopyOf[i] = xf2Var.I1();
            i = i2;
        }
        xf2Var.Q0();
        double[] dArrCopyOf2 = Arrays.copyOf(dArrCopyOf, i);
        Function function = this.c;
        return function != null ? function.apply(dArrCopyOf2) : dArrCopyOf2;
    }
}
