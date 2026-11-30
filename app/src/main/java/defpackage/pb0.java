package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pb0 implements fh1 {
    public final iz3 a;

    public pb0(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static pb0 a(iz3 iz3Var) {
        return new pb0(iz3Var);
    }

    public static boolean c(Context context) {
        return bb0$c.n(context);
    }

    public Boolean b() {
        return Boolean.valueOf(c((Context) this.a.get()));
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
