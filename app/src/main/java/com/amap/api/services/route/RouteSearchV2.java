package com.amap.api.services.route;

import android.content.Context;
import com.amap.api.col.s.bn;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRouteSearchV2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RouteSearchV2 {
    private IRouteSearchV2 a;

    public RouteSearchV2(Context context) throws AMapException {
        if (this.a == null) {
            try {
                this.a = new bn(context);
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof AMapException) {
                    throw ((AMapException) e);
                }
            }
        }
    }

    public BusRouteResultV2 calculateBusRoute(RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery) throws AMapException {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            return iRouteSearchV2.calculateBusRoute(routeSearchV2$BusRouteQuery);
        }
        return null;
    }

    public void calculateBusRouteAsyn(RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery) {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.calculateBusRouteAsyn(routeSearchV2$BusRouteQuery);
        }
    }

    public DriveRouteResultV2 calculateDriveRoute(RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery) throws AMapException {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            return iRouteSearchV2.calculateDriveRoute(routeSearchV2$DriveRouteQuery);
        }
        return null;
    }

    public void calculateDriveRouteAsyn(RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery) {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.calculateDriveRouteAsyn(routeSearchV2$DriveRouteQuery);
        }
    }

    public RideRouteResultV2 calculateRideRoute(RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery) throws AMapException {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            return iRouteSearchV2.calculateRideRoute(routeSearchV2$RideRouteQuery);
        }
        return null;
    }

    public void calculateRideRouteAsyn(RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery) {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.calculateRideRouteAsyn(routeSearchV2$RideRouteQuery);
        }
    }

    public WalkRouteResultV2 calculateWalkRoute(RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery) throws AMapException {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            return iRouteSearchV2.calculateWalkRoute(routeSearchV2$WalkRouteQuery);
        }
        return null;
    }

    public void calculateWalkRouteAsyn(RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery) {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.calculateWalkRouteAsyn(routeSearchV2$WalkRouteQuery);
        }
    }

    public void setRouteSearchListener(RouteSearchV2$OnRouteSearchListener routeSearchV2$OnRouteSearchListener) {
        IRouteSearchV2 iRouteSearchV2 = this.a;
        if (iRouteSearchV2 != null) {
            iRouteSearchV2.setRouteSearchListener(routeSearchV2$OnRouteSearchListener);
        }
    }
}
