package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k93 extends gd3 {
    public static final k93 c = new k93();
    public static final long d = wq1.a("[Z");

    public k93() {
        super(boolean[].class);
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
        boolean[] zArr = new boolean[iQ2];
        for (int i = 0; i < iQ2; i++) {
            zArr[i] = xf2Var.F1();
        }
        return zArr;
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
        boolean[] zArrCopyOf = new boolean[16];
        int i = 0;
        while (!xf2Var.O0()) {
            int i2 = i + 1;
            if (i2 - zArrCopyOf.length > 0) {
                int length = zArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                zArrCopyOf = Arrays.copyOf(zArrCopyOf, i3);
            }
            zArrCopyOf[i] = xf2Var.F1();
            i = i2;
        }
        xf2Var.Q0();
        return Arrays.copyOf(zArrCopyOf, i);
    }
}
