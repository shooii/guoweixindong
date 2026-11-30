package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RideRouteResult;
import com.amap.api.services.route.RouteSearch$RideRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class an extends b<RouteSearch$RideRouteQuery, RideRouteResult> {
    public an(Context context, RouteSearch$RideRouteQuery routeSearch$RideRouteQuery) {
        super(context, routeSearch$RideRouteQuery);
    }

    private static RideRouteResult c(String str) throws AMapException {
        return r.j(str);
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
        stringBuffer.append(j.a(((RouteSearch$RideRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(j.a(((RouteSearch$RideRouteQuery) ((a) this).b).getFromAndTo().getTo()));
        stringBuffer.append("&output=json&geometry=false");
        if (TextUtils.isEmpty(((RouteSearch$RideRouteQuery) ((a) this).b).getExtensions())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch$RideRouteQuery) ((a) this).b).getExtensions());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.b() + "/direction/bicycling?";
    }
}
