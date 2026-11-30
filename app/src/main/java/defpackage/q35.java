package defpackage;

import android.util.Base64;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class q35 {
    public static q35$a a() {
        return new tk$b().d(lx3.DEFAULT);
    }

    public abstract String b();

    public abstract byte[] c();

    public abstract lx3 d();

    public q35 e(lx3 lx3Var) {
        return a().b(b()).d(lx3Var).c(c()).a();
    }

    public final String toString() {
        return String.format("TransportContext(%s, %s, %s)", b(), d(), c() == null ? "" : Base64.encodeToString(c(), 2));
    }
}
