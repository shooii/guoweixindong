package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.RouteSearch$DrivePlanQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bm$6 implements Runnable {
    final /* synthetic */ RouteSearch$DrivePlanQuery a;
    final /* synthetic */ bm b;

    public bm$6(bm bmVar, RouteSearch$DrivePlanQuery routeSearch$DrivePlanQuery) {
        this.b = bmVar;
        this.a = routeSearch$DrivePlanQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.what = 105;
        messageObtainMessage.arg1 = 18;
        Bundle bundle = new Bundle();
        DriveRoutePlanResult driveRoutePlanResultCalculateDrivePlan = null;
        try {
            try {
                driveRoutePlanResultCalculateDrivePlan = this.b.calculateDrivePlan(this.a);
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            } catch (AMapException e) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            }
        } finally {
            messageObtainMessage.obj = bm.d(this.b);
            bundle.putParcelable("result", driveRoutePlanResultCalculateDrivePlan);
            messageObtainMessage.setData(bundle);
            bm.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
