package com.amap.api.col.s;

import android.content.Context;
import android.os.Handler;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.interfaces.IDistanceSearch;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch$DistanceQuery;
import com.amap.api.services.route.DistanceSearch$OnDistanceSearchListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class be implements IDistanceSearch {
    private static final String a = "be";
    private Context b;
    private Handler c;
    private DistanceSearch$OnDistanceSearchListener d;

    public be(Context context) throws AMapException {
        cb cbVarA = ca.a(context, i.a(false));
        if (cbVarA.a != ca$c.SuccessCode) {
            String str = cbVarA.b;
            throw new AMapException(str, 1, str, cbVarA.a.a());
        }
        this.b = context.getApplicationContext();
        this.c = u.a();
    }

    private static boolean a(DistanceSearch$DistanceQuery distanceSearch$DistanceQuery) {
        return distanceSearch$DistanceQuery.getDestination() == null || distanceSearch$DistanceQuery.getOrigins() == null || distanceSearch$DistanceQuery.getOrigins().size() <= 0;
    }

    public static /* synthetic */ Handler b(be beVar) {
        return beVar.c;
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public DistanceResult calculateRouteDistance(DistanceSearch$DistanceQuery distanceSearch$DistanceQuery) throws AMapException {
        try {
            s.a(this.b);
            if (distanceSearch$DistanceQuery == null) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            if (a(distanceSearch$DistanceQuery)) {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            }
            DistanceSearch$DistanceQuery distanceSearch$DistanceQueryClone = distanceSearch$DistanceQuery.clone();
            DistanceResult distanceResultB = new k(this.b, distanceSearch$DistanceQueryClone).b();
            if (distanceResultB != null) {
                distanceResultB.setDistanceQuery(distanceSearch$DistanceQueryClone);
            }
            return distanceResultB;
        } catch (AMapException e) {
            j.a(e, a, "calculateWalkRoute");
            throw e;
        }
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public void calculateRouteDistanceAsyn(DistanceSearch$DistanceQuery distanceSearch$DistanceQuery) {
        at.a().a(new be$1(this, distanceSearch$DistanceQuery));
    }

    @Override // com.amap.api.services.interfaces.IDistanceSearch
    public void setDistanceSearchListener(DistanceSearch$OnDistanceSearchListener distanceSearch$OnDistanceSearchListener) {
        this.d = distanceSearch$OnDistanceSearchListener;
    }

    public static /* synthetic */ DistanceSearch$OnDistanceSearchListener a(be beVar) {
        return beVar.d;
    }
}
