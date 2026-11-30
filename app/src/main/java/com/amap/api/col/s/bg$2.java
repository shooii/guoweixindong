package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeQuery;
import com.amap.api.services.geocoder.GeocodeResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bg$2 implements Runnable {
    final /* synthetic */ GeocodeQuery a;
    final /* synthetic */ bg b;

    public bg$2(bg bgVar, GeocodeQuery geocodeQuery) {
        this.b = bgVar;
        this.a = geocodeQuery;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.Handler] */
    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        try {
            try {
                messageObtainMessage.what = 200;
                messageObtainMessage.arg1 = 2;
                messageObtainMessage.arg2 = 1000;
                u$e u_e = new u$e();
                u_e.b = bg.a(this.b);
                messageObtainMessage.obj = u_e;
                u_e.a = new GeocodeResult(this.a, this.b.getFromLocationName(this.a));
            } catch (AMapException e) {
                messageObtainMessage.arg2 = e.getErrorCode();
            }
        } finally {
            bg.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
