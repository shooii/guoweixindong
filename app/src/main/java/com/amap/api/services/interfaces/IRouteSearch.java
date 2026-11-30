package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch$BusRouteQuery;
import com.amap.api.services.route.RouteSearch$DrivePlanQuery;
import com.amap.api.services.route.RouteSearch$DriveRouteQuery;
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
public interface IRouteSearch {
    BusRouteResult calculateBusRoute(RouteSearch$BusRouteQuery routeSearch$BusRouteQuery) throws AMapException;

    void calculateBusRouteAsyn(RouteSearch$BusRouteQuery routeSearch$BusRouteQuery);

    DriveRoutePlanResult calculateDrivePlan(RouteSearch$DrivePlanQuery routeSearch$DrivePlanQuery) throws AMapException;

    void calculateDrivePlanAsyn(RouteSearch$DrivePlanQuery routeSearch$DrivePlanQuery);

    DriveRouteResult calculateDriveRoute(RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery) throws AMapException;

    void calculateDriveRouteAsyn(RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery);

    RideRouteResult calculateRideRoute(RouteSearch$RideRouteQuery routeSearch$RideRouteQuery) throws AMapException;

    void calculateRideRouteAsyn(RouteSearch$RideRouteQuery routeSearch$RideRouteQuery);

    TruckRouteRestult calculateTruckRoute(RouteSearch$TruckRouteQuery routeSearch$TruckRouteQuery) throws AMapException;

    void calculateTruckRouteAsyn(RouteSearch$TruckRouteQuery routeSearch$TruckRouteQuery);

    WalkRouteResult calculateWalkRoute(RouteSearch$WalkRouteQuery routeSearch$WalkRouteQuery) throws AMapException;

    void calculateWalkRouteAsyn(RouteSearch$WalkRouteQuery routeSearch$WalkRouteQuery);

    void setOnRoutePlanSearchListener(RouteSearch$OnRoutePlanSearchListener routeSearch$OnRoutePlanSearchListener);

    void setOnTruckRouteSearchListener(RouteSearch$OnTruckRouteSearchListener routeSearch$OnTruckRouteSearchListener);

    void setRouteSearchListener(RouteSearch$OnRouteSearchListener routeSearch$OnRouteSearchListener);
}
