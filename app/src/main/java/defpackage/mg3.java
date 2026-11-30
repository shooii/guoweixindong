package defpackage;

import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mg3 extends xh3 {
    public static final mg3 d = new mg3(null, null);
    public static final byte[] e = wd2.b("[F");
    public static final long f = wq1.a("[F");
    public final DecimalFormat b;
    public final Function c;

    public mg3(DecimalFormat decimalFormat) {
        this.b = decimalFormat;
        this.c = null;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Function function = this.c;
        float[] fArr = (function == null || obj == null) ? (float[]) obj : (float[]) function.apply(obj);
        DecimalFormat decimalFormat = this.b;
        if (decimalFormat == null) {
            ig2Var.h1(fArr);
        } else {
            ig2Var.i1(fArr, decimalFormat);
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.m0(obj, type)) {
            ig2Var.b2(e, f);
        }
        Function function = this.c;
        ig2Var.h1((function == null || obj == null) ? (float[]) obj : (float[]) function.apply(obj));
    }

    public mg3(Function function, DecimalFormat decimalFormat) {
        this.c = function;
        this.b = decimalFormat;
    }
}
