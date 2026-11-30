package androidx.media3.exoplayer;

import defpackage.cv2$b;
import defpackage.dv3;
import defpackage.it2;
import defpackage.iz4;
import defpackage.jc0;
import defpackage.k54;
import defpackage.kb4;
import defpackage.zr1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface p extends o$b {
    default boolean A(long j) {
        return false;
    }

    void B(iz4 iz4Var);

    default long E(long j, long j2) {
        if (getState() == 1) {
            return (isReady() || d()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    void F(zr1[] zr1VarArr, kb4 kb4Var, long j, long j2, cv2$b cv2_b);

    void H(long j, boolean z);

    void I(int i, dv3 dv3Var, jc0 jc0Var);

    q J();

    kb4 O();

    long P();

    it2 Q();

    boolean d();

    void e();

    int f();

    void g(long j, long j2);

    String getName();

    int getState();

    boolean isReady();

    boolean j();

    void l(k54 k54Var, zr1[] zr1VarArr, kb4 kb4Var, long j, boolean z, boolean z2, long j2, long j3, cv2$b cv2_b);

    void o();

    void release();

    void reset();

    void start();

    void stop();

    void w();

    boolean z();

    default void n() {
    }

    default void L(float f, float f2) {
    }
}
