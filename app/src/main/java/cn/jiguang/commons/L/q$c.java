package cn.jiguang.commons.L;

import android.location.LocationListener;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q$c implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ LocationListener b;
    final /* synthetic */ q c;

    public q$c(q qVar, String str, LocationListener locationListener) {
        this.c = qVar;
        this.a = str;
        this.b = locationListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            q.c(this.c).requestLocationUpdates(this.a, 2000L, BitmapDescriptorFactory.HUE_RED, this.b);
            cn.jiguang.commons.w.a.a("LocationUtils", "loc:req_registered:" + this.a);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:req_err:" + e.getMessage());
            q qVar = this.c;
            q.a(qVar, (CountDownLatch) q.d(qVar).get());
        }
    }
}
