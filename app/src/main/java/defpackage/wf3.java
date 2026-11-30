package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wf3 extends xh3 {
    public static final wf3 d = new wf3(null, null);
    public final DecimalFormat b;
    public final Function c;

    public wf3(DecimalFormat decimalFormat, Function function) {
        this.b = decimalFormat;
        this.c = function;
    }

    @Override // defpackage.xh3
    public Function a() {
        return this.c;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Function function = this.c;
        ig2Var.Z0((function == null || obj == null) ? (BigDecimal) obj : (BigDecimal) function.apply(obj), j, this.b);
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        Function function = this.c;
        ig2Var.Z0((function == null || obj == null) ? (BigDecimal) obj : (BigDecimal) function.apply(obj), j, this.b);
    }
}
