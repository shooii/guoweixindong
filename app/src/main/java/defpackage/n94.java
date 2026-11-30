package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class n94 implements fh1 {
    public final iz3 a;

    public n94(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static n94 a(iz3 iz3Var) {
        return new n94(iz3Var);
    }

    public static m94 c(Context context) {
        return new m94(context);
    }

    public m94 b() {
        return c((Context) this.a.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
