package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class nb0 implements fh1 {
    public final iz3 a;
    public final iz3 b;

    public nb0(iz3 iz3Var, iz3 iz3Var2) {
        this.a = iz3Var;
        this.b = iz3Var2;
    }

    public static nb0 a(iz3 iz3Var, iz3 iz3Var2) {
        return new nb0(iz3Var, iz3Var2);
    }

    public static boolean c(Context context, int i) {
        return bb0$c.l(context, i);
    }

    public Boolean b() {
        return Boolean.valueOf(c((Context) this.a.get(), ((Integer) this.b.get()).intValue()));
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
