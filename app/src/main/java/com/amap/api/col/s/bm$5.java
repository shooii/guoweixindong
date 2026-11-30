package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RouteSearch$TruckRouteQuery;
import com.amap.api.services.route.TruckRouteRestult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bm$5 implements Runnable {
    final /* synthetic */ RouteSearch$TruckRouteQuery a;
    final /* synthetic */ bm b;

    public bm$5(bm bmVar, RouteSearch$TruckRouteQuery routeSearch$TruckRouteQuery) {
        this.b = bmVar;
        this.a = routeSearch$TruckRouteQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.what = 104;
        messageObtainMessage.arg1 = 17;
        Bundle bundle = new Bundle();
        TruckRouteRestult truckRouteRestultCalculateTruckRoute = null;
        try {
            try {
                truckRouteRestultCalculateTruckRoute = this.b.calculateTruckRoute(this.a);
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            } catch (AMapException e) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            }
        } finally {
            messageObtainMessage.obj = bm.c(this.b);
            bundle.putParcelable("result", truckRouteRestultCalculateTruckRoute);
            messageObtainMessage.setData(bundle);
            bm.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
