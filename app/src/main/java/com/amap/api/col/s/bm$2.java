package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.RouteSearch$BusRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bm$2 implements Runnable {
    final /* synthetic */ RouteSearch$BusRouteQuery a;
    final /* synthetic */ bm b;

    public bm$2(bm bmVar, RouteSearch$BusRouteQuery routeSearch$BusRouteQuery) {
        this.b = bmVar;
        this.a = routeSearch$BusRouteQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.what = 100;
        messageObtainMessage.arg1 = 1;
        Bundle bundle = new Bundle();
        BusRouteResult busRouteResultCalculateBusRoute = null;
        try {
            try {
                busRouteResultCalculateBusRoute = this.b.calculateBusRoute(this.a);
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            } catch (AMapException e) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            }
        } finally {
            messageObtainMessage.obj = bm.a(this.b);
            bundle.putParcelable("result", busRouteResultCalculateBusRoute);
            messageObtainMessage.setData(bundle);
            bm.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
