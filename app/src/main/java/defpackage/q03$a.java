package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class q03$a {
    public final List a = new ArrayList();
    public Executor b;

    public q03$a a(en3 en3Var) {
        this.a.add(en3Var);
        return this;
    }

    public q03 b() {
        return new q03(this.a, null, this.b, true, null);
    }
}
