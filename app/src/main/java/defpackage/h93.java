package defpackage;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h93 extends gd3 {
    public static final h93 e = new h93(null);
    public final Function c;
    public final Function d;

    public h93(Function function) {
        super(BigDecimal.class);
        this.c = new a05();
        this.d = function;
    }

    @Override // defpackage.w63
    public Object createInstance(Map map, long j) {
        Object objApply = map.get("value");
        if (objApply == null) {
            objApply = map.get("$numberDecimal");
        }
        if (!(objApply instanceof BigDecimal)) {
            objApply = this.c.apply(objApply);
        }
        BigDecimal bigDecimal = (BigDecimal) objApply;
        Function function = this.d;
        return function != null ? function.apply(bigDecimal) : bigDecimal;
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        BigDecimal bigDecimalB1 = xf2Var.B1();
        Function function = this.d;
        return function != null ? function.apply(bigDecimalB1) : bigDecimalB1;
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        BigDecimal bigDecimalB1 = xf2Var.B1();
        Function function = this.d;
        return function != null ? function.apply(bigDecimalB1) : bigDecimalB1;
    }
}
