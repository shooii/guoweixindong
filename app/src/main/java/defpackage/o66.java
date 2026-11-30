package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class o66 implements xe6 {
    protected int zza = 0;

    public abstract int g(ih6 ih6Var);

    public final byte[] h() {
        try {
            int iA = a();
            byte[] bArr = new byte[iA];
            g96 g96Var = new g96(bArr, 0, iA);
            b(g96Var);
            g96Var.c();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }
}
