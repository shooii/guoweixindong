package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bc$1 implements Runnable {
    final /* synthetic */ bc a;

    public bc$1(bc bcVar) {
        this.a = bcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        try {
            try {
                messageObtainMessage.arg1 = 7;
                u$b u_b = new u$b();
                u_b.b = bc.a(this.a);
                messageObtainMessage.obj = u_b;
                BusStationResult busStationResultSearchBusStation = this.a.searchBusStation();
                messageObtainMessage.what = 1000;
                u_b.a = busStationResultSearchBusStation;
            } catch (AMapException e) {
                messageObtainMessage.what = e.getErrorCode();
            }
        } finally {
            bc.b(this.a).sendMessage(messageObtainMessage);
        }
    }
}
