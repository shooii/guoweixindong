package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cg3 extends xh3 {
    public static final cg3 c = new cg3(null);
    public static final byte[] d = wd2.b("[C");
    public static final long e = wq1.a("[C");
    public final Function b;

    public cg3(Function function) {
        this.b = function;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Function function = this.b;
        char[] cArr = (function == null || obj == null) ? (char[]) obj : (char[]) function.apply(obj);
        if (ig2Var.c) {
            ig2Var.U1(cArr, 0, cArr.length);
        } else {
            ig2Var.S1(new String(cArr));
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.n0(obj, type, j)) {
            ig2Var.b2(d, e);
        }
        Function function = this.b;
        char[] cArr = (function == null || obj == null) ? (char[]) obj : (char[]) function.apply(obj);
        ig2Var.U1(cArr, 0, cArr.length);
    }
}
