package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qu implements a74 {
    public final l31 a;

    public qu(l31 l31Var) {
        this.a = l31Var;
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ boolean a(Object obj, jn3 jn3Var) {
        return d((ByteBuffer) obj, jn3Var);
    }

    @Override // defpackage.a74
    public /* bridge */ /* synthetic */ u64 b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((ByteBuffer) obj, i, i2, jn3Var);
    }

    public u64 c(ByteBuffer byteBuffer, int i, int i2, jn3 jn3Var) {
        return this.a.g(byteBuffer, i, i2, jn3Var);
    }

    public boolean d(ByteBuffer byteBuffer, jn3 jn3Var) {
        return this.a.q(byteBuffer);
    }
}
