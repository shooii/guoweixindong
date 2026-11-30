package defpackage;

import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s91 extends xh4 {
    @Override // defpackage.xh4
    public wx2 b(ey2 ey2Var, ByteBuffer byteBuffer) {
        return new wx2(c(new op3(byteBuffer.array(), byteBuffer.limit())));
    }

    public r91 c(op3 op3Var) {
        return new r91((String) fw3.n(op3Var.K()), (String) fw3.n(op3Var.K()), op3Var.J(), op3Var.J(), Arrays.copyOfRange(op3Var.f(), op3Var.g(), op3Var.j()));
    }
}
