package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xh4 implements ay2 {
    @Override // defpackage.ay2
    public final wx2 a(ey2 ey2Var) {
        ByteBuffer byteBuffer = (ByteBuffer) fw3.n(ey2Var.d);
        fw3.d(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(ey2Var, byteBuffer);
    }

    public abstract wx2 b(ey2 ey2Var, ByteBuffer byteBuffer);
}
