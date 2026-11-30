package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RouteSearchV2$DriveRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bn$1 implements Runnable {
    final /* synthetic */ RouteSearchV2$DriveRouteQuery a;
    final /* synthetic */ bn b;

    public bn$1(bn bnVar, RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery) {
        this.b = bnVar;
        this.a = routeSearchV2$DriveRouteQuery;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.os.Handler] */
    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.what = 101;
        messageObtainMessage.arg1 = 101;
        Bundle bundle = new Bundle();
        DriveRouteResultV2 driveRouteResultV2CalculateDriveRoute = null;
        try {
            try {
                driveRouteResultV2CalculateDriveRoute = this.b.calculateDriveRoute(this.a);
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            } catch (AMapException e) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            }
        } finally {
            messageObtainMessage.obj = bn.a(this.b);
            bundle.putParcelable("result", driveRouteResultV2CalculateDriveRoute);
            messageObtainMessage.setData(bundle);
            bn.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
