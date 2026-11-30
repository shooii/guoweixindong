package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p93 extends gd3 {
    public static final p93 c = new p93();

    public p93() {
        super(Character.class);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.Z0()) {
            return null;
        }
        return Character.valueOf(xf2Var.G1());
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        String strE2 = xf2Var.E2();
        if (strE2 == null) {
            return null;
        }
        return Character.valueOf(strE2.charAt(0));
    }
}
