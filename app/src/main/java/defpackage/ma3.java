package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ma3 extends gd3 {
    public static final ma3 c = new ma3();

    public ma3() {
        super(Long.class);
    }

    public Long a(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.U1();
    }

    public Long b(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.U1();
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
