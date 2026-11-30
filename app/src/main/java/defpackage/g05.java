package defpackage;

import java.util.List;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g05 implements Function {
    public final Double a;

    public g05(Double d) {
        this.a = d;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return this.a;
        }
        if (obj instanceof Boolean) {
            return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return str.isEmpty() ? this.a : Double.valueOf(Double.parseDouble(str));
        }
        if (!(obj instanceof List)) {
            le2.a("can not cast to Double ", obj.getClass());
            return null;
        }
        List list = (List) obj;
        vd2 vd2Var = new vd2(list.size());
        for (int i = 0; i < list.size(); i++) {
            vd2Var.add(apply(list.get(i)));
        }
        return vd2Var;
    }
}
