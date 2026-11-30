package cn.jiguang.commons.J;

import android.location.GnssStatus;
import android.location.GnssStatus$Callback;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$b extends GnssStatus$Callback {
    final /* synthetic */ a$f a;
    final /* synthetic */ a b;

    public a$b(a aVar, a$f a_f) {
        this.b = aVar;
        this.a = a_f;
    }

    @Override // android.location.GnssStatus$Callback
    public void onFirstFix(int i) {
        cn.jiguang.commons.w.a.a("GpsStatusManager", "gnss first fix:" + i);
    }

    @Override // android.location.GnssStatus$Callback
    public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
        a.a(this.b, this.a);
    }

    @Override // android.location.GnssStatus$Callback
    public void onStarted() {
        cn.jiguang.commons.w.a.a("GpsStatusManager", "gnss started");
    }

    @Override // android.location.GnssStatus$Callback
    public void onStopped() {
        cn.jiguang.commons.w.a.a("GpsStatusManager", "gnss stopped");
    }
}
