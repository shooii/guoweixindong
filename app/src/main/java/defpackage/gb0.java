package defpackage;

import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gb0 implements fh1 {
    public final iz3 a;

    public gb0(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static gb0 a(iz3 iz3Var) {
        return new gb0(iz3Var);
    }

    public static zc4 c(ExecutorService executorService) {
        return (zc4) bw3.d(bb0$c.e(executorService));
    }

    public zc4 b() {
        return c((ExecutorService) this.a.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
