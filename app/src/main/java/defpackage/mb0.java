package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mb0 implements fh1 {
    public final iz3 a;
    public final iz3 b;
    public final iz3 c;

    public mb0(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        this.a = iz3Var;
        this.b = iz3Var2;
        this.c = iz3Var3;
    }

    public static mb0 a(iz3 iz3Var, iz3 iz3Var2, iz3 iz3Var3) {
        return new mb0(iz3Var, iz3Var2, iz3Var3);
    }

    public static bb0$b c(ExecutorService executorService, zc4 zc4Var, ExecutorService executorService2) {
        return (bb0$b) bw3.d(bb0$c.k(executorService, zc4Var, executorService2));
    }

    public bb0$b b() {
        return c((ExecutorService) this.a.get(), (zc4) this.b.get(), (ExecutorService) this.c.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
