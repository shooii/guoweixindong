package defpackage;

import android.content.Context;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t9 implements fi2 {
    public final int b;
    public final fi2 c;

    public t9(int i, fi2 fi2Var) {
        this.b = i;
        this.c = fi2Var;
    }

    public static fi2 c(Context context) {
        return new t9(context.getResources().getConfiguration().uiMode & 48, dd.c(context));
    }

    @Override // defpackage.fi2
    public void b(MessageDigest messageDigest) {
        this.c.b(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }

    @Override // defpackage.fi2
    public boolean equals(Object obj) {
        if (obj instanceof t9) {
            t9 t9Var = (t9) obj;
            if (this.b == t9Var.b && this.c.equals(t9Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fi2
    public int hashCode() {
        return b85.o(this.c, this.b);
    }
}
