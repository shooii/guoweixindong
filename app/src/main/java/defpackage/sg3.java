package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sg3 extends xh3 {
    public static final sg3 c = new sg3(null);
    public static final byte[] d = wd2.b("[I");
    public static final long e = wq1.a("[I");
    public final Function b;

    public sg3(Function function) {
        this.b = function;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
        } else {
            Function function = this.b;
            ig2Var.p1(function != null ? (int[]) function.apply(obj) : (int[]) obj);
        }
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
        ig2Var.p1(function != null ? (int[]) function.apply(obj) : (int[]) obj);
    }
}
