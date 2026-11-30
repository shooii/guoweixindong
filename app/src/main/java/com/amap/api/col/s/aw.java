package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RouteSearchV2$WalkRouteQuery;
import com.amap.api.services.route.WalkRouteResultV2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class aw extends b<RouteSearchV2$WalkRouteQuery, WalkRouteResultV2> {
    public aw(Context context, RouteSearchV2$WalkRouteQuery routeSearchV2$WalkRouteQuery) {
        super(context, routeSearchV2$WalkRouteQuery);
    }

    private static WalkRouteResultV2 c(String str) throws AMapException {
        return r.f(str);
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
        stringBuffer.append(j.a(((RouteSearchV2$WalkRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(j.a(((RouteSearchV2$WalkRouteQuery) ((a) this).b).getFromAndTo().getTo()));
        stringBuffer.append("&output=json&isindoor=");
        stringBuffer.append(((RouteSearchV2$WalkRouteQuery) ((a) this).b).isIndoor() ? 1 : 0);
        stringBuffer.append("&alternative_route=");
        stringBuffer.append(((RouteSearchV2$WalkRouteQuery) ((a) this).b).getAlternativeRoute());
        stringBuffer.append("&show_fields=");
        stringBuffer.append(j.a(((RouteSearchV2$WalkRouteQuery) ((a) this).b).getShowFields()));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.c() + "/direction/walking?";
    }
}
