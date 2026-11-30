package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class na3 extends gd3 {
    public static final na3 c = new na3();
    public static final long d = wq1.a("[Long");

    public na3() {
        super(Long[].class);
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Long[] lArr = new Long[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            Long lValueOf = null;
            if (obj != null) {
                if (obj instanceof Number) {
                    lValueOf = Long.valueOf(((Number) obj).longValue());
                } else {
                    Function functionT = ce2.i().t(obj.getClass(), Long.class);
                    if (functionT == null) {
                        le2.a("can not cast to Integer ", obj.getClass());
                        return null;
                    }
                    lValueOf = (Long) functionT.apply(obj);
                }
            }
            lArr[i] = lValueOf;
            i++;
        }
        return lArr;
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.S0((byte) -110)) {
            long jG2 = xf2Var.G2();
            if (jG2 != d && jG2 != oa3.e && jG2 != ka3.d && jG2 != la3.e) {
                he2.a(xf2Var.s0("not support type " + xf2Var.m0()));
                return null;
            }
        }
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        Long[] lArr = new Long[iQ2];
        for (int i = 0; i < iQ2; i++) {
            lArr[i] = xf2Var.U1();
        }
        return lArr;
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
        Long[] lArr = new Long[16];
        int i = 0;
        while (!xf2Var.O0()) {
            if (xf2Var.w0()) {
                he2.a(xf2Var.s0("input end"));
                return null;
            }
            int i2 = i + 1;
            if (i2 - lArr.length > 0) {
                int length = lArr.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                lArr = (Long[]) Arrays.copyOf(lArr, i3);
            }
            lArr[i] = xf2Var.U1();
            i = i2;
        }
        xf2Var.Q0();
        return Arrays.copyOf(lArr, i);
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(long j) {
        return super.createInstance(j);
    }
}
