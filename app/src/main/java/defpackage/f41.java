package defpackage;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface f41 {
    public static final f41 a = new f41$a();

    x31 a(e41$a e41_a, zr1 zr1Var);

    void b(Looper looper, dv3 dv3Var);

    int c(zr1 zr1Var);

    default f41$b d(e41$a e41_a, zr1 zr1Var) {
        return f41$b.a;
    }

    default void prepare() {
    }

    default void release() {
    }
}
