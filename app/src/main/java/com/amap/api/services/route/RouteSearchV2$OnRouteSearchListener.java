package com.amap.api.services.route;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface RouteSearchV2$OnRouteSearchListener {
    void onBusRouteSearched(BusRouteResultV2 busRouteResultV2, int i);

    void onDriveRouteSearched(DriveRouteResultV2 driveRouteResultV2, int i);

    void onRideRouteSearched(RideRouteResultV2 rideRouteResultV2, int i);

    void onWalkRouteSearched(WalkRouteResultV2 walkRouteResultV2, int i);
}
