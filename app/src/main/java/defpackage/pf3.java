package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pf3 extends xh3 {
    public static final pf3 b = new pf3();
    public static final byte[] c = wd2.b("[BigDecimal");

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            if (!ig2Var.a0(ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask)) {
                ig2Var.G1();
                return;
            } else {
                ig2Var.C0();
                ig2Var.e();
                return;
            }
        }
        BigDecimal[] bigDecimalArr = (BigDecimal[]) obj;
        ig2Var.C0();
        for (int i = 0; i < bigDecimalArr.length; i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            ig2Var.Z0(bigDecimalArr[i], 0L, null);
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        if (ig2Var.m0(obj, type)) {
            ig2Var.b2(c, -2138534155605614069L);
        }
        BigDecimal[] bigDecimalArr = (BigDecimal[]) obj;
        ig2Var.D0(bigDecimalArr.length);
        for (BigDecimal bigDecimal : bigDecimalArr) {
            ig2Var.Z0(bigDecimal, 0L, null);
        }
    }
}
