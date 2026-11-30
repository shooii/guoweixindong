package defpackage;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nc3 extends gd3 {
    public static final nc3 c = new nc3();

    public nc3() {
        super(Number[].class);
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        Number[] numberArr = new Number[collection.size()];
        int i = 0;
        for (Object objApply : collection) {
            if (objApply != null && !(objApply instanceof Number)) {
                Function functionT = ce2.i().t(objApply.getClass(), Number.class);
                if (functionT == null) {
                    le2.a("can not cast to Number ", objApply.getClass());
                    return null;
                }
                objApply = functionT.apply(objApply);
            }
            numberArr[i] = (Number) objApply;
            i++;
        }
        return numberArr;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        int iQ2 = xf2Var.Q2();
        if (iQ2 == -1) {
            return null;
        }
        Number[] numberArr = new Number[iQ2];
        for (int i = 0; i < iQ2; i++) {
            numberArr[i] = xf2Var.w2();
        }
        return numberArr;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Q1()) {
            return null;
        }
        if (!xf2Var.P0()) {
            he2.a(xf2Var.s0("TODO"));
            return null;
        }
        Number[] numberArr = new Number[16];
        int i = 0;
        while (!xf2Var.O0()) {
            int i2 = i + 1;
            if (i2 - numberArr.length > 0) {
                int length = numberArr.length;
                int i3 = length + (length >> 1);
                if (i3 - i2 < 0) {
                    i3 = i2;
                }
                numberArr = (Number[]) Arrays.copyOf(numberArr, i3);
            }
            numberArr[i] = xf2Var.w2();
            i = i2;
        }
        xf2Var.Q0();
        return Arrays.copyOf(numberArr, i);
    }
}
