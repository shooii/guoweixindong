package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yf3 extends xh3 {
    public static final yf3 c = new yf3(null);
    public static final byte[] d = wd2.b("[Z");
    public static final long e = wq1.a("[Z");
    public final Function b;

    public yf3(Function function) {
        this.b = function;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Function function = this.b;
        ig2Var.P0((function == null || obj == null) ? (boolean[]) obj : (boolean[]) function.apply(obj));
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (ig2Var.n0(obj, type, j)) {
            ig2Var.b2(d, e);
        }
        Function function = this.b;
        ig2Var.P0((function == null || obj == null) ? (boolean[]) obj : (boolean[]) function.apply(obj));
    }
}
