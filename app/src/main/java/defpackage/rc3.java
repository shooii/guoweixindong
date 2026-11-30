package defpackage;

import java.lang.reflect.Type;
import java.util.OptionalDouble;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rc3 extends gd3 {
    public static final rc3 c = new rc3();

    public rc3() {
        super(OptionalDouble.class);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Double dH1 = xf2Var.H1();
        return dH1 == null ? OptionalDouble.empty() : OptionalDouble.of(dH1.doubleValue());
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Double dH1 = xf2Var.H1();
        return dH1 == null ? OptionalDouble.empty() : OptionalDouble.of(dH1.doubleValue());
    }
}
