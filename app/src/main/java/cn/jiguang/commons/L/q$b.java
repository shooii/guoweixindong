package cn.jiguang.commons.L;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q$b implements LocationListener {
    final /* synthetic */ CountDownLatch a;
    final /* synthetic */ q b;

    public q$b(q qVar, CountDownLatch countDownLatch) {
        this.b = qVar;
        this.a = countDownLatch;
    }

    @Override // android.location.LocationListener
    public void onLocationChanged(Location location) {
        try {
            try {
                cn.jiguang.commons.p001c.j jVarA = q.a(this.b, location);
                if (jVarA != null) {
                    q.a(this.b, jVarA);
                    cn.jiguang.commons.w.a.a("LocationUtils", "loc:callback:ok:" + location.getProvider());
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("LocationUtils", "loc:callback:err:" + e.getMessage());
            }
        } finally {
            q.a(this.b, this.a);
        }
    }

    @Override // android.location.LocationListener
    public void onProviderDisabled(String str) {
        cn.jiguang.commons.w.a.f("LocationUtils", "loc:provider_disabled:" + str);
        q.a(this.b, this.a);
    }

    @Override // android.location.LocationListener
    public void onStatusChanged(String str, int i, Bundle bundle) {
        if (i == 0) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:provider_out:" + str);
            q.a(this.b, this.a);
        }
    }

    @Override // android.location.LocationListener
    public void onProviderEnabled(String str) {
    }
}
