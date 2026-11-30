package defpackage;

import java.nio.ByteBuffer;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uu$b {
    public final Queue a = b85.e(0);

    public synchronized ux1 a(ByteBuffer byteBuffer) {
        ux1 ux1Var;
        try {
            ux1Var = (ux1) this.a.poll();
            if (ux1Var == null) {
                ux1Var = new ux1();
            }
        } catch (Throwable th) {
            throw th;
        }
        return ux1Var.p(byteBuffer);
    }

    public synchronized void b(ux1 ux1Var) {
        ux1Var.a();
        this.a.offer(ux1Var);
    }
}
