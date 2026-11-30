package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class la3 extends gd3 {
    public static final la3 d = new la3(int[].class, null);
    public static final long e = wq1.a("[I");
    public final Function c;

    public la3(Class cls, Function function) {
        super(cls);
        this.c = function;
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        int iIntValue;
        int[] iArr = new int[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            if (obj == null) {
                iIntValue = 0;
            } else if (obj instanceof Number) {
                iIntValue = ((Number) obj).intValue();
            } else {
                Function functionT = ce2.i().t(obj.getClass(), Integer.TYPE);
                if (functionT == null) {
                    le2.a("can not cast to int ", obj.getClass());
                    return null;
                }
                iIntValue = ((Integer) functionT.apply(obj)).intValue();
            }
            iArr[i] = iIntValue;
            i++;
        }
        Function function = this.c;
        return function != null ? function.apply(iArr) : iArr;
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110)) {
            long jG2 = xf2Var.G2();
            if (jG2 != e && jG2 != ka3.d) {
                le2.a("not support autoType : ", xf2Var.m0());
                return null;
            }
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        int[] iArr = new int[iQ2];
        for (int i = 0; i < iQ2; i++) {
            iArr[i] = xf2Var.T1();
        }
        Function function = this.c;
        return function != null ? function.apply(iArr) : iArr;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.A0()) {
            return readJSONBObject(xf2Var, type, obj, j);
        }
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
        int[] iArrCopyOf = new int[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - iArrCopyOf.length > 0) {
                int length = iArrCopyOf.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            }
            iArrCopyOf[i] = xf2Var.T1();
            i = i2;
        }
        xf2Var.Q0();
        int[] iArrCopyOf2 = Arrays.copyOf(iArrCopyOf, i);
        Function function = this.c;
        return function != null ? function.apply(iArrCopyOf2) : iArrCopyOf2;
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(long j) {
        return super.createInstance(j);
    }
}
