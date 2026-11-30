package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.RegeocodeQuery;
import com.amap.api.services.geocoder.RegeocodeResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bg$1 implements Runnable {
    final /* synthetic */ RegeocodeQuery a;
    final /* synthetic */ bg b;

    public bg$1(bg bgVar, RegeocodeQuery regeocodeQuery) {
        this.b = bgVar;
        this.a = regeocodeQuery;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.Handler] */
    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        try {
            try {
                messageObtainMessage.arg1 = 2;
                messageObtainMessage.what = 201;
                u$k u_k = new u$k();
                u_k.b = bg.a(this.b);
                messageObtainMessage.obj = u_k;
                u_k.a = new RegeocodeResult(this.a, this.b.getFromLocation(this.a));
                messageObtainMessage.arg2 = 1000;
            } catch (AMapException e) {
                messageObtainMessage.arg2 = e.getErrorCode();
            }
        } finally {
            bg.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
