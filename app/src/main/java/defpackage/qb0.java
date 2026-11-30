package defpackage;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qb0 implements fh1 {
    public final iz3 a;

    public qb0(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static qb0 a(iz3 iz3Var) {
        return new qb0(iz3Var);
    }

    public static LocationManager c(Context context) {
        return (LocationManager) bw3.d(bb0$c.o(context));
    }

    public LocationManager b() {
        return c((Context) this.a.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
