package com.amap.api.services.route;

import android.content.Context;
import com.amap.api.col.s.be;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IDistanceSearch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class DistanceSearch {
    public static final String EXTENSIONS_ALL = "all";
    public static final String EXTENSIONS_BASE = "base";
    public static final int TYPE_DISTANCE = 0;
    public static final int TYPE_DRIVING_DISTANCE = 1;
    public static final int TYPE_WALK_DISTANCE = 3;
    private IDistanceSearch a;

    public DistanceSearch(Context context) throws AMapException {
        if (this.a == null) {
            try {
                this.a = new be(context);
            } catch (Exception e) {
                e.printStackTrace();
                if (e instanceof AMapException) {
                    throw ((AMapException) e);
                }
            }
        }
    }

    public DistanceResult calculateRouteDistance(DistanceSearch$DistanceQuery distanceSearch$DistanceQuery) throws AMapException {
        IDistanceSearch iDistanceSearch = this.a;
        if (iDistanceSearch != null) {
            return iDistanceSearch.calculateRouteDistance(distanceSearch$DistanceQuery);
        }
        return null;
    }

    public void calculateRouteDistanceAsyn(DistanceSearch$DistanceQuery distanceSearch$DistanceQuery) {
        IDistanceSearch iDistanceSearch = this.a;
        if (iDistanceSearch != null) {
            iDistanceSearch.calculateRouteDistanceAsyn(distanceSearch$DistanceQuery);
        }
    }

    public void setDistanceSearchListener(DistanceSearch$OnDistanceSearchListener distanceSearch$OnDistanceSearchListener) {
        IDistanceSearch iDistanceSearch = this.a;
        if (iDistanceSearch != null) {
            iDistanceSearch.setDistanceSearchListener(distanceSearch$OnDistanceSearchListener);
        }
    }
}
