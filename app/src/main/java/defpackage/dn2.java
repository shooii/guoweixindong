package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dn2 implements fh1 {
    public final iz3 a;
    public final iz3 b;

    public dn2(iz3 iz3Var, iz3 iz3Var2) {
        this.a = iz3Var;
        this.b = iz3Var2;
    }

    public static dn2 a(iz3 iz3Var, iz3 iz3Var2) {
        return new dn2(iz3Var, iz3Var2);
    }

    public static cn2 c(Context context, en2 en2Var) {
        return new cn2(context, en2Var);
    }

    public cn2 b() {
        return c((Context) this.a.get(), (en2) this.b.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
