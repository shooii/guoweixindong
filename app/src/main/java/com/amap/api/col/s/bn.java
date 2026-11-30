package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRouteSearchV2;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RouteSearchV2$BusRouteQuery;
import com.amap.api.services.route.RouteSearchV2$DriveRouteQuery;
import com.amap.api.services.route.RouteSearchV2$FromAndTo;
import com.amap.api.services.route.RouteSearchV2$OnRouteSearchListener;
import com.amap.api.services.route.RouteSearchV2$RideRouteQuery;
import com.amap.api.services.route.RouteSearchV2$WalkRouteQuery;
import com.amap.api.services.route.WalkRouteResultV2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bn implements IRouteSearchV2 {
    private RouteSearchV2$OnRouteSearchListener a;
    private Context b;
    private Handler c;

    public bn(Context context) throws AMapException {
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.b = context.getApplicationContext();
        this.c = u.a();
    }

    private static boolean a(RouteSearchV2$FromAndTo routeSearchV2$FromAndTo) {
        return (routeSearchV2$FromAndTo == null || routeSearchV2$FromAndTo.getFrom() == null || routeSearchV2$FromAndTo.getTo() == null) ? false : true;
    }

    public static /* synthetic */ Handler b(bn bnVar) {
        return bnVar.c;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final BusRouteResultV2 calculateBusRoute(RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery) throws AMapException {
        try {
            s.a(this.b);
            if (routeSearchV2$BusRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearchV2$BusRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQueryClone = routeSearchV2$BusRouteQuery.clone();
            BusRouteResultV2 busRouteResultV2B = new d(this.b, routeSearchV2$BusRouteQueryClone).b();
            if (busRouteResultV2B != null) {
                busRouteResultV2B.setBusQuery(routeSearchV2$BusRouteQueryClone);
            }
            return busRouteResultV2B;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculateBusRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateBusRouteAsyn(RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery) {
        try {
            at.a().a(new bn$4(this, routeSearchV2$BusRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateBusRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final DriveRouteResultV2 calculateDriveRoute(RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery) throws AMapException {
        try {
            s.a(this.b);
            if (routeSearchV2$DriveRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearchV2$DriveRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            al.a().a(routeSearchV2$DriveRouteQuery.getPassedByPoints());
            al.a().b(routeSearchV2$DriveRouteQuery.getAvoidpolygons());
            RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQueryClone = routeSearchV2$DriveRouteQuery.clone();
            DriveRouteResultV2 driveRouteResultV2B = new o(this.b, routeSearchV2$DriveRouteQueryClone).b();
            if (driveRouteResultV2B != null) {
                driveRouteResultV2B.setDriveQuery(routeSearchV2$DriveRouteQueryClone);
            }
            return driveRouteResultV2B;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculateDriveRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateDriveRouteAsyn(RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery) {
        try {
            at.a().a(new bn$1(this, routeSearchV2$DriveRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateDriveRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final RideRouteResultV2 calculateRideRoute(RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery) throws AMapException {
        try {
            s.a(this.b);
            if (routeSearchV2$RideRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearchV2$RideRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            al.a().a(routeSearchV2$RideRouteQuery.getFromAndTo());
            RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQueryClone = routeSearchV2$RideRouteQuery.clone();
            RideRouteResultV2 rideRouteResultV2B = new ao(this.b, routeSearchV2$RideRouteQueryClone).b();
            if (rideRouteResultV2B != null) {
                rideRouteResultV2B.setRideQuery(routeSearchV2$RideRouteQueryClone);
            }
            return rideRouteResultV2B;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculaterideRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateRideRouteAsyn(RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery) {
        try {
            at.a().a(new bn$3(this, routeSearchV2$RideRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateRideRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final WalkRouteResultV2 calculateWalkRoute(RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery) throws AMapException {
        try {
            s.a(this.b);
            if (routeSearchV2$WalkRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearchV2$WalkRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            al.a().b(routeSearchV2$WalkRouteQuery.getFromAndTo());
            RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQueryClone = routeSearchV2$WalkRouteQuery.clone();
            WalkRouteResultV2 walkRouteResultV2B = new aw(this.b, routeSearchV2$WalkRouteQueryClone).b();
            if (walkRouteResultV2B != null) {
                walkRouteResultV2B.setWalkQuery(routeSearchV2$WalkRouteQueryClone);
            }
            return walkRouteResultV2B;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculateWalkRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void calculateWalkRouteAsyn(RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery) {
        try {
            at.a().a(new bn$2(this, routeSearchV2$WalkRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateWalkRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearchV2
    public final void setRouteSearchListener(RouteSearchV2$OnRouteSearchListener routeSearchV2$OnRouteSearchListener) {
        this.a = routeSearchV2$OnRouteSearchListener;
    }

    public static /* synthetic */ RouteSearchV2$OnRouteSearchListener a(bn bnVar) {
        return bnVar.a;
    }
}
