package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class dd4 {
    public static final zc4 a = ca4.i(new dd4$h());
    public static final zc4 b = ca4.f(new dd4$b());
    public static final zc4 c = ca4.g(new dd4$c());
    public static final zc4 d = p25.c();
    public static final zc4 e = ca4.h(new dd4$f());

    public static zc4 a() {
        return ca4.l(b);
    }

    public static zc4 b(Executor executor) {
        return c(executor, false, false);
    }

    public static zc4 c(Executor executor, boolean z, boolean z2) {
        return ca4.d(executor, z, z2);
    }

    public static zc4 d() {
        return d;
    }
}
