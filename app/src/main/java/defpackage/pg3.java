package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pg3 extends xh3 {
    public static final pg3 c = new pg3(null);
    public static final byte[] d = wd2.b("[S");
    public static final long e = wq1.a("[S");
    public final Function b;

    public pg3(Function function) {
        this.b = function;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Function function = this.b;
        short[] sArr = function != null ? (short[]) function.apply(obj) : (short[]) obj;
        ig2Var.C0();
        for (int i = 0; i < sArr.length; i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            ig2Var.m1(sArr[i]);
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.m0(obj, type)) {
            ig2Var.b2(d, e);
        }
        Function function = this.b;
        short[] sArr = (function == null || obj == null) ? (short[]) obj : (short[]) function.apply(obj);
        ig2Var.D0(sArr.length);
        for (short s : sArr) {
            ig2Var.m1(s);
        }
    }
}
