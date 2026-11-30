package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class lq5$b implements LocationListener {
    public lq5 a;

    public lq5$b(lq5 lq5Var) {
        this.a = lq5Var;
    }

    public final void a() {
        this.a = null;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            new StringBuilder("tid=").append(Thread.currentThread().getId());
            zp5.a();
            lq5 lq5Var = this.a;
            if (lq5Var != null) {
                lq5.n(lq5Var, location);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        try {
            lq5 lq5Var = this.a;
            if (lq5Var != null) {
                lq5.o(lq5Var, str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        try {
            lq5 lq5Var = this.a;
            if (lq5Var != null) {
                lq5.l(lq5Var, i);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
    }
}
