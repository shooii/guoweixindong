package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch$DistanceQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class be$1 implements Runnable {
    final /* synthetic */ DistanceSearch$DistanceQuery a;
    final /* synthetic */ be b;

    public be$1(be beVar, DistanceSearch$DistanceQuery distanceSearch$DistanceQuery) {
        this.b = beVar;
        this.a = distanceSearch$DistanceQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.what = 400;
        messageObtainMessage.arg1 = 16;
        Bundle bundle = new Bundle();
        DistanceResult distanceResultCalculateRouteDistance = null;
        try {
            try {
                distanceResultCalculateRouteDistance = this.b.calculateRouteDistance(this.a);
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            } catch (AMapException e) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            }
        } finally {
            messageObtainMessage.obj = be.a(this.b);
            bundle.putParcelable("result", distanceResultCalculateRouteDistance);
            messageObtainMessage.setData(bundle);
            be.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}
