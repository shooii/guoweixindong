package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface d54 extends Executor {
    static d54 j(Executor executor, wj0 wj0Var) {
        return new d54$a(executor, wj0Var);
    }

    void release();
}
