package defpackage;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class jq5$a implements LocationListener {
    public jq5 a;

    public jq5$a(jq5 jq5Var) {
        this.a = jq5Var;
    }

    public final void a() {
        this.a = null;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        try {
            jq5 jq5Var = this.a;
            if (jq5Var != null) {
                jq5.l(jq5Var, location);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        try {
            jq5 jq5Var = this.a;
            if (jq5Var != null) {
                jq5.j(jq5Var);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        if ("gps".equalsIgnoreCase(str)) {
            zp5.a();
        }
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        try {
            jq5 jq5Var = this.a;
            if (jq5Var != null) {
                jq5.k(jq5Var, i);
            }
        } catch (Throwable unused) {
        }
    }
}
