package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ng {
    public static final ByteBuffer a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    boolean d();

    ByteBuffer e();

    void f(ng$b ng_b);

    void g(ByteBuffer byteBuffer);

    ng$a h(ng$a ng_a);

    void i();

    boolean isActive();

    void reset();

    default long j(long j) {
        return j;
    }
}
