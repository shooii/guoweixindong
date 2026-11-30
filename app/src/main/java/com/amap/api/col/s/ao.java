package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RideRouteResultV2;
import com.amap.api.services.route.RouteSearchV2$RideRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ao extends b<RouteSearchV2$RideRouteQuery, RideRouteResultV2> {
    public ao(Context context, RouteSearchV2$RideRouteQuery routeSearchV2$RideRouteQuery) {
        super(context, routeSearchV2$RideRouteQuery);
    }

    private static RideRouteResultV2 c(String str) throws AMapException {
        return r.k(str);
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("key=");
        stringBuffer.append(br.f(((a) this).e));
        stringBuffer.append("&origin=");
        stringBuffer.append(j.a(((RouteSearchV2$RideRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(j.a(((RouteSearchV2$RideRouteQuery) ((a) this).b).getFromAndTo().getTo()));
        stringBuffer.append("&output=json&show_fields=");
        stringBuffer.append(j.a(((RouteSearchV2$RideRouteQuery) ((a) this).b).getShowFields()));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.c() + "/direction/bicycling?";
    }
}
