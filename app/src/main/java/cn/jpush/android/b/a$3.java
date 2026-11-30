package cn.jpush.android.b;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import cn.jpush.android.helper.Logger;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.services.geocoder.GeocodeSearch;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$3 extends Handler {
    final /* synthetic */ a a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$3(a aVar, Looper looper) {
        super(looper);
        this.a = aVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        String str;
        switch (message.what) {
            case 1000:
                Logger.d("CustomGeofenAction", "period task tid " + Thread.currentThread().getId());
                a aVar = this.a;
                a.a(aVar, a.c(aVar));
                break;
            case 1001:
                a.e(this.a);
                try {
                    if (a.f(this.a) == null || !a.f(this.a).equals(GeocodeSearch.GPS)) {
                        str = "Network provider time out!";
                    } else {
                        Logger.dd("CustomGeofenAction", "GPS provider time out!");
                        a.a(this.a, "network");
                        if (a.a(this.a).isProviderEnabled(a.f(this.a))) {
                            a.a(this.a).requestLocationUpdates(a.f(this.a), 2000L, BitmapDescriptorFactory.HUE_RED, a.g(this.a));
                            a.i(this.a).sendEmptyMessageDelayed(1001, a.h(this.a) / 2);
                            return;
                        }
                        str = "Network provider is disabled";
                    }
                    Logger.dd("CustomGeofenAction", str);
                } catch (Throwable th) {
                    Logger.dd("CustomGeofenAction", "request location error#" + th);
                }
                a.b(this.a).set(false);
                return;
            case 1002:
                break;
            default:
                return;
        }
        a.d(this.a);
    }
}
