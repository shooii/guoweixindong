package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ln4 implements j75, y62, p34 {
    public static final bi0$a P = bi0$a.a("camerax.core.streamSharing.captureTypes", List.class);
    public final ln3 O;

    public ln4(ln3 ln3Var) {
        this.O = ln3Var;
    }

    public List e0() {
        return (List) d(P);
    }

    @Override // defpackage.p34
    public bi0 m() {
        return this.O;
    }
}
