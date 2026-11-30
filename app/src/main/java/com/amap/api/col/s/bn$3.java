package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RouteSearchV2$RideRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bn$3 implements Runnable {
    final /* synthetic */ RouteSearchV2$RideRouteQuery a;
    final /* synthetic */ bn b;

    public bn$3(bn bnVar, RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery) {
        this.b = bnVar;
        this.a = routeSearchV2$RideRouteQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.what = 103;
        messageObtainMessage.arg1 = 101;
        Bundle bundle = new Bundle();
        RideRouteResultV2 rideRouteResultV2CalculateRideRoute = null;
        try {
            try {
                rideRouteResultV2CalculateRideRoute = this.b.calculateRideRoute(this.a);
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            } catch (AMapException e) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            }
        } finally {
            messageObtainMessage.obj = bn.a(this.b);
            bundle.putParcelable("result", rideRouteResultV2CalculateRideRoute);
            messageObtainMessage.setData(bundle);
            bn.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
