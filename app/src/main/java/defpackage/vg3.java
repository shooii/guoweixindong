package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vg3 extends xh3 {
    public static final vg3 c = new vg3(null);
    public static final byte[] d = wd2.b("[J");
    public static final long e = wq1.a("[J");
    public final Function b;

    public vg3(Function function) {
        this.b = function;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        be3 be3VarL = (ig2Var.a.a.g & 4) != 0 ? ig2Var.a.l(Long.class) : null;
        Function function = this.b;
        long[] jArr = function != null ? (long[]) function.apply(obj) : (long[]) obj;
        if (be3VarL == null || be3VarL == qg3.b) {
            ig2Var.s1(jArr);
            return;
        }
        ig2Var.C0();
        for (int i = 0; i < jArr.length; i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            be3VarL.write(ig2Var, Long.valueOf(jArr[i]), Integer.valueOf(i), Long.TYPE, j);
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
            ig2Var.b2(d, e);
        }
        Function function = this.b;
        ig2Var.s1(function != null ? (long[]) function.apply(obj) : (long[]) obj);
    }
}
