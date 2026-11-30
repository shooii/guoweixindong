package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RouteSearchV2$BusRouteQuery;
import com.amap.api.services.route.RouteSearchV2$DriveRouteQuery;
import com.amap.api.services.route.RouteSearchV2$OnRouteSearchListener;
import com.amap.api.services.route.RouteSearchV2$RideRouteQuery;
import com.amap.api.services.route.RouteSearchV2$WalkRouteQuery;
import com.amap.api.services.route.WalkRouteResultV2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface IRouteSearchV2 {
    BusRouteResultV2 calculateBusRoute(RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery) throws AMapException;

    void calculateBusRouteAsyn(RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery);

    DriveRouteResultV2 calculateDriveRoute(RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery) throws AMapException;

    void calculateDriveRouteAsyn(RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery);

    RideRouteResultV2 calculateRideRoute(RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery) throws AMapException;

    void calculateRideRouteAsyn(RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery);

    WalkRouteResultV2 calculateWalkRoute(RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery) throws AMapException;

    void calculateWalkRouteAsyn(RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery);

    void setRouteSearchListener(RouteSearchV2$OnRouteSearchListener routeSearchV2$OnRouteSearchListener);
}
