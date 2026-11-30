package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mf4$c implements mf4$d {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final mf4$d b;

    public mf4$c(mf4$d mf4_d) {
        this.b = mf4_d;
    }

    @Override // defpackage.mf4$d
    public void a(mf4 mf4Var, mf4$g mf4_g) {
        if (this.a.get()) {
            return;
        }
        this.b.a(mf4Var, mf4_g);
    }

    public void b() {
        this.a.set(true);
    }
}
