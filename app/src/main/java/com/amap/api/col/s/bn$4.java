package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.RouteSearchV2$BusRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bn$4 implements Runnable {
    final /* synthetic */ RouteSearchV2$BusRouteQuery a;
    final /* synthetic */ bn b;

    public bn$4(bn bnVar, RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery) {
        this.b = bnVar;
        this.a = routeSearchV2$BusRouteQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.arg1 = 101;
        Bundle bundle = new Bundle();
        BusRouteResultV2 busRouteResultV2CalculateBusRoute = null;
        try {
            try {
                busRouteResultV2CalculateBusRoute = this.b.calculateBusRoute(this.a);
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            } catch (AMapException e) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            }
        } finally {
            messageObtainMessage.obj = bn.a(this.b);
            bundle.putParcelable("result", busRouteResultV2CalculateBusRoute);
            messageObtainMessage.setData(bundle);
            bn.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
