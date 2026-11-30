package com.amap.api.services.route;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface RouteSearch$OnRouteSearchListener {
    void onBusRouteSearched(BusRouteResult busRouteResult, int i);

    void onDriveRouteSearched(DriveRouteResult driveRouteResult, int i);

    void onRideRouteSearched(RideRouteResult rideRouteResult, int i);

    void onWalkRouteSearched(WalkRouteResult walkRouteResult, int i);
}
