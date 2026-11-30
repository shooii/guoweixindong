package defpackage;

import android.content.ContentResolver;
import android.location.LocationManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ia0 implements fh1 {
    public final iz3 a;
    public final iz3 b;

    public ia0(iz3 iz3Var, iz3 iz3Var2) {
        this.a = iz3Var;
        this.b = iz3Var2;
    }

    public static ia0 a(iz3 iz3Var, iz3 iz3Var2) {
        return new ia0(iz3Var, iz3Var2);
    }

    public static ha0 c(ContentResolver contentResolver, LocationManager locationManager) {
        return new ha0(contentResolver, locationManager);
    }

    public ha0 b() {
        return c((ContentResolver) this.a.get(), (LocationManager) this.b.get());
    }

    @Override // defpackage.iz3
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
