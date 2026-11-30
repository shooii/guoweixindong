package com.amap.api.services.interfaces;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch$DistanceQuery;
import com.amap.api.services.route.DistanceSearch$OnDistanceSearchListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface IDistanceSearch {
    DistanceResult calculateRouteDistance(DistanceSearch$DistanceQuery distanceSearch$DistanceQuery) throws AMapException;

    void calculateRouteDistanceAsyn(DistanceSearch$DistanceQuery distanceSearch$DistanceQuery);

    void setDistanceSearchListener(DistanceSearch$OnDistanceSearchListener distanceSearch$OnDistanceSearchListener);
}
