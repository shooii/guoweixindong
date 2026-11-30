package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResult;
import com.amap.api.services.route.RouteSearch$BusRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c extends b<RouteSearch$BusRouteQuery, BusRouteResult> {
    public c(Context context, RouteSearch$BusRouteQuery routeSearch$BusRouteQuery) {
        super(context, routeSearch$BusRouteQuery);
    }

    private static BusRouteResult c(String str) throws AMapException {
        return r.a(str);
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
        stringBuffer.append(j.a(((RouteSearch$BusRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(j.a(((RouteSearch$BusRouteQuery) ((a) this).b).getFromAndTo().getTo()));
        String city = ((RouteSearch$BusRouteQuery) ((a) this).b).getCity();
        if (!r.i(city)) {
            city = b.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(city);
        }
        if (!r.i(((RouteSearch$BusRouteQuery) ((a) this).b).getCity())) {
            String strB = b.b(city);
            stringBuffer.append("&cityd=");
            stringBuffer.append(strB);
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearch$BusRouteQuery) ((a) this).b).getMode());
        stringBuffer.append(sb.toString());
        stringBuffer.append("&nightflag=");
        stringBuffer.append(((RouteSearch$BusRouteQuery) ((a) this).b).getNightFlag());
        if (TextUtils.isEmpty(((RouteSearch$BusRouteQuery) ((a) this).b).getExtensions())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch$BusRouteQuery) ((a) this).b).getExtensions());
        }
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.a() + "/direction/transit/integrated?";
    }
}
