package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ja1 {
    public final gz3 a;

    public ja1(gz3 gz3Var) {
        this.a = gz3Var;
    }

    public Executor a(Executor executor) {
        return executor != null ? executor : (Executor) this.a.get();
    }
}
