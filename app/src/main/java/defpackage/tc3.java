package defpackage;

import java.lang.reflect.Type;
import java.util.OptionalLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tc3 extends gd3 {
    public static final tc3 c = new tc3();

    public tc3() {
        super(OptionalLong.class);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Long lU1 = xf2Var.U1();
        return lU1 == null ? OptionalLong.empty() : OptionalLong.of(lU1.longValue());
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Long lU1 = xf2Var.U1();
        return lU1 == null ? OptionalLong.empty() : OptionalLong.of(lU1.longValue());
    }
}
