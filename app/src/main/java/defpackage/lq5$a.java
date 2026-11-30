package defpackage;

import android.location.GnssStatus;
import android.location.GnssStatus$Callback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class lq5$a extends GnssStatus$Callback {
    public final /* synthetic */ lq5 a;

    public lq5$a(lq5 lq5Var) {
        this.a = lq5Var;
    }

    @Override // android.location.GnssStatus$Callback
    public final void onFirstFix(int i) {
        lq5.F();
    }

    @Override // android.location.GnssStatus$Callback
    public final void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        lq5.m(this.a, gnssStatus);
    }

    @Override // android.location.GnssStatus$Callback
    public final void onStarted() {
        lq5.E();
    }

    @Override // android.location.GnssStatus$Callback
    public final void onStopped() {
        lq5.k(this.a);
    }
}
