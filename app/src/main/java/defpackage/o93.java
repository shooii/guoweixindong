package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o93 extends gd3 {
    public static final o93 d = new o93(null);
    public static final long e = wq1.a("[C");
    public final Function c;

    public o93(Function function) {
        super(char[].class);
        this.c = function;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110) && xf2Var.G2() != e) {
            le2.a("not support autoType : ", xf2Var.m0());
            return null;
        }
        if (xf2Var.F0()) {
            return xf2Var.E2().toCharArray();
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        char[] cArr = new char[iQ2];
        for (int i = 0; i < iQ2; i++) {
            if (xf2Var.z0()) {
                cArr[i] = (char) xf2Var.T1();
            } else {
                cArr[i] = xf2Var.E2().charAt(0);
            }
        }
        Function function = this.c;
        return function != null ? function.apply(cArr) : cArr;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Q1()) {
            return null;
        }
        if (xf2Var.U() == '\"') {
            char[] charArray = xf2Var.E2().toCharArray();
            Function function = this.c;
            return function != null ? function.apply(charArray) : charArray;
        }
        if (!xf2Var.P0()) {
            he2.a(xf2Var.s0("TODO"));
            return null;
        }
        char[] cArrCopyOf = new char[16];
        int i = 0;
        while (!xf2Var.O0()) {
            int i2 = i + 1;
            if (i2 - cArrCopyOf.length > 0) {
                int length = cArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                cArrCopyOf = Arrays.copyOf(cArrCopyOf, i3);
            }
            if (xf2Var.z0()) {
                cArrCopyOf[i] = (char) xf2Var.T1();
            } else {
                String strE2 = xf2Var.E2();
                cArrCopyOf[i] = strE2 == null ? (char) 0 : strE2.charAt(0);
            }
            i = i2;
        }
        xf2Var.Q0();
        char[] cArrCopyOf2 = Arrays.copyOf(cArrCopyOf, i);
        Function function2 = this.c;
        return function2 != null ? function2.apply(cArrCopyOf2) : cArrCopyOf2;
    }
}
