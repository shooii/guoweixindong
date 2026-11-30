package defpackage;

import java.lang.reflect.Type;
import java.util.OptionalInt;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sc3 extends gd3 {
    public static final sc3 c = new sc3();

    public sc3() {
        super(OptionalInt.class);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Integer numS1 = xf2Var.S1();
        return numS1 == null ? OptionalInt.empty() : OptionalInt.of(numS1.intValue());
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Integer numS1 = xf2Var.S1();
        return numS1 == null ? OptionalInt.empty() : OptionalInt.of(numS1.intValue());
    }
}
