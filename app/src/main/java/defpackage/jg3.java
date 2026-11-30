package defpackage;

import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jg3 extends xh3 {
    public static final jg3 d = new jg3(null);
    public static final byte[] e = wd2.b("[D");
    public static final long f = wq1.a("[D");
    public final DecimalFormat b;
    public final Function c;

    public jg3(DecimalFormat decimalFormat) {
        this.b = decimalFormat;
        this.c = null;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Function function = this.c;
        double[] dArr = (function == null || obj == null) ? (double[]) obj : (double[]) function.apply(obj);
        DecimalFormat decimalFormat = this.b;
        if (decimalFormat == null) {
            ig2Var.c1(dArr);
        } else {
            ig2Var.d1(dArr, decimalFormat);
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.m0(obj, type)) {
            ig2Var.b2(e, f);
        }
        Function function = this.c;
        ig2Var.c1((function == null || obj == null) ? (double[]) obj : (double[]) function.apply(obj));
    }

    public jg3(Function function, DecimalFormat decimalFormat) {
        this.c = function;
        this.b = decimalFormat;
    }
}
