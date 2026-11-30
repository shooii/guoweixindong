package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IRouteSearch;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch$BusRouteQuery;
import com.amap.api.services.route.RouteSearch$DrivePlanQuery;
import com.amap.api.services.route.RouteSearch$DriveRouteQuery;
import com.amap.api.services.route.RouteSearch$FromAndTo;
import com.amap.api.services.route.RouteSearch$OnRoutePlanSearchListener;
import com.amap.api.services.route.RouteSearch$OnRouteSearchListener;
import com.amap.api.services.route.RouteSearch$OnTruckRouteSearchListener;
import com.amap.api.services.route.RouteSearch$RideRouteQuery;
import com.amap.api.services.route.RouteSearch$TruckRouteQuery;
import com.amap.api.services.route.RouteSearch$WalkRouteQuery;
import com.amap.api.services.route.TruckRouteRestult;
import com.amap.api.services.route.WalkRouteResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bm implements IRouteSearch {
    private RouteSearch$OnRouteSearchListener a;
    private RouteSearch$OnTruckRouteSearchListener b;
    private RouteSearch$OnRoutePlanSearchListener c;
    private Context d;
    private Handler e;

    public bm(Context context) throws AMapException {
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.d = context.getApplicationContext();
        this.e = u.a();
    }

    private static boolean a(RouteSearch$FromAndTo routeSearch$FromAndTo) {
        return (routeSearch$FromAndTo == null || routeSearch$FromAndTo.getFrom() == null || routeSearch$FromAndTo.getTo() == null) ? false : true;
    }

    public static /* synthetic */ Handler b(bm bmVar) {
        return bmVar.e;
    }

    public static /* synthetic */ RouteSearch$OnTruckRouteSearchListener c(bm bmVar) {
        return bmVar.b;
    }

    public static /* synthetic */ RouteSearch$OnRoutePlanSearchListener d(bm bmVar) {
        return bmVar.c;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final BusRouteResult calculateBusRoute(RouteSearch$BusRouteQuery routeSearch$BusRouteQuery) throws AMapException {
        try {
            s.a(this.d);
            if (routeSearch$BusRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearch$BusRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            RouteSearch$BusRouteQuery routeSearch$BusRouteQueryClone = routeSearch$BusRouteQuery.clone();
            BusRouteResult busRouteResultB = new c(this.d, routeSearch$BusRouteQueryClone).b();
            if (busRouteResultB != null) {
                busRouteResultB.setBusQuery(routeSearch$BusRouteQueryClone);
            }
            return busRouteResultB;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculateBusRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateBusRouteAsyn(RouteSearch$BusRouteQuery routeSearch$BusRouteQuery) {
        try {
            at.a().a(new bm$2(this, routeSearch$BusRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateBusRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final DriveRoutePlanResult calculateDrivePlan(RouteSearch$DrivePlanQuery routeSearch$DrivePlanQuery) throws AMapException {
        try {
            s.a(this.d);
            if (routeSearch$DrivePlanQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearch$DrivePlanQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            DriveRoutePlanResult driveRoutePlanResultB = new m(this.d, routeSearch$DrivePlanQuery.clone()).b();
            if (driveRoutePlanResultB != null) {
                driveRoutePlanResultB.setDrivePlanQuery(routeSearch$DrivePlanQuery);
            }
            return driveRoutePlanResultB;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculateDrivePlan");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateDrivePlanAsyn(RouteSearch$DrivePlanQuery routeSearch$DrivePlanQuery) {
        try {
            at.a().a(new bm$6(this, routeSearch$DrivePlanQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateTruckRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final DriveRouteResult calculateDriveRoute(RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery) throws AMapException {
        try {
            s.a(this.d);
            if (routeSearch$DriveRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearch$DriveRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            al.a().a(routeSearch$DriveRouteQuery.getPassedByPoints());
            al.a().b(routeSearch$DriveRouteQuery.getAvoidpolygons());
            RouteSearch$DriveRouteQuery routeSearch$DriveRouteQueryClone = routeSearch$DriveRouteQuery.clone();
            DriveRouteResult driveRouteResultB = new n(this.d, routeSearch$DriveRouteQueryClone).b();
            if (driveRouteResultB != null) {
                driveRouteResultB.setDriveQuery(routeSearch$DriveRouteQueryClone);
            }
            return driveRouteResultB;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculateDriveRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateDriveRouteAsyn(RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery) {
        try {
            at.a().a(new bm$3(this, routeSearch$DriveRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateDriveRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final RideRouteResult calculateRideRoute(RouteSearch$RideRouteQuery routeSearch$RideRouteQuery) throws AMapException {
        try {
            s.a(this.d);
            if (routeSearch$RideRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearch$RideRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            al.a().a(routeSearch$RideRouteQuery.getFromAndTo());
            RouteSearch$RideRouteQuery routeSearch$RideRouteQueryClone = routeSearch$RideRouteQuery.clone();
            RideRouteResult rideRouteResultB = new an(this.d, routeSearch$RideRouteQueryClone).b();
            if (rideRouteResultB != null) {
                rideRouteResultB.setRideQuery(routeSearch$RideRouteQueryClone);
            }
            return rideRouteResultB;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculaterideRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateRideRouteAsyn(RouteSearch$RideRouteQuery routeSearch$RideRouteQuery) {
        try {
            at.a().a(new bm$4(this, routeSearch$RideRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateRideRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final TruckRouteRestult calculateTruckRoute(RouteSearch$TruckRouteQuery routeSearch$TruckRouteQuery) throws AMapException {
        try {
            s.a(this.d);
            if (routeSearch$TruckRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearch$TruckRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            al.a().a(routeSearch$TruckRouteQuery.getFromAndTo(), routeSearch$TruckRouteQuery.getPassedByPoints());
            al.a().a(routeSearch$TruckRouteQuery.getPassedByPoints());
            RouteSearch$TruckRouteQuery routeSearch$TruckRouteQueryClone = routeSearch$TruckRouteQuery.clone();
            TruckRouteRestult truckRouteRestultB = new au(this.d, routeSearch$TruckRouteQueryClone).b();
            if (truckRouteRestultB != null) {
                truckRouteRestultB.setTruckQuery(routeSearch$TruckRouteQueryClone);
            }
            return truckRouteRestultB;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculateDriveRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateTruckRouteAsyn(RouteSearch$TruckRouteQuery routeSearch$TruckRouteQuery) {
        try {
            at.a().a(new bm$5(this, routeSearch$TruckRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateTruckRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final WalkRouteResult calculateWalkRoute(RouteSearch$WalkRouteQuery routeSearch$WalkRouteQuery) throws AMapException {
        try {
            s.a(this.d);
            if (routeSearch$WalkRouteQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (!a(routeSearch$WalkRouteQuery.getFromAndTo())) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            al.a().b(routeSearch$WalkRouteQuery.getFromAndTo());
            RouteSearch$WalkRouteQuery routeSearch$WalkRouteQueryClone = routeSearch$WalkRouteQuery.clone();
            WalkRouteResult walkRouteResultB = new av(this.d, routeSearch$WalkRouteQueryClone).b();
            if (walkRouteResultB != null) {
                walkRouteResultB.setWalkQuery(routeSearch$WalkRouteQueryClone);
            }
            return walkRouteResultB;
        } catch (AMapException e) {
            j.a(e, "RouteSearch", "calculateWalkRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void calculateWalkRouteAsyn(RouteSearch$WalkRouteQuery routeSearch$WalkRouteQuery) {
        try {
            at.a().a(new bm$1(this, routeSearch$WalkRouteQuery));
        } catch (Throwable th) {
            j.a(th, "RouteSearch", "calculateWalkRouteAsyn");
        }
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void setOnRoutePlanSearchListener(RouteSearch$OnRoutePlanSearchListener routeSearch$OnRoutePlanSearchListener) {
        this.c = routeSearch$OnRoutePlanSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void setOnTruckRouteSearchListener(RouteSearch$OnTruckRouteSearchListener routeSearch$OnTruckRouteSearchListener) {
        this.b = routeSearch$OnTruckRouteSearchListener;
    }

    @Override // com.amap.api.services.interfaces.IRouteSearch
    public final void setRouteSearchListener(RouteSearch$OnRouteSearchListener routeSearch$OnRouteSearchListener) {
        this.a = routeSearch$OnRouteSearchListener;
    }

    public static /* synthetic */ RouteSearch$OnRouteSearchListener a(bm bmVar) {
        return bmVar.a;
    }
}
