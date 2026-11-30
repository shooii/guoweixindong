package defpackage;

import java.lang.reflect.Type;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i93 extends gd3 {
    public static final i93 c = new i93();

    public i93() {
        super(BigInteger.class);
    }

    public BigInteger a(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.C1();
    }

    public BigInteger b(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.C1();
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return a(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public /* bridge */ /* synthetic */ Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        return b(xf2Var, type, obj, j);
    }
}
