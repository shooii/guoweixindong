package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.BusRouteResultV2;
import com.amap.api.services.route.RouteSearchV2$BusRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d extends b<RouteSearchV2$BusRouteQuery, BusRouteResultV2> {
    public d(Context context, RouteSearchV2$BusRouteQuery routeSearchV2$BusRouteQuery) {
        super(context, routeSearchV2$BusRouteQuery);
    }

    private static BusRouteResultV2 c(String str) throws AMapException {
        return r.b(str);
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
        stringBuffer.append(j.a(((RouteSearchV2$BusRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
        stringBuffer.append("&destination=");
        stringBuffer.append(j.a(((RouteSearchV2$BusRouteQuery) ((a) this).b).getFromAndTo().getTo()));
        String city = ((RouteSearchV2$BusRouteQuery) ((a) this).b).getCity();
        if (!r.i(city)) {
            city = b.b(city);
            stringBuffer.append("&city1=");
            stringBuffer.append(city);
        }
        if (!r.i(((RouteSearchV2$BusRouteQuery) ((a) this).b).getCity())) {
            String strB = b.b(city);
            stringBuffer.append("&city2=");
            stringBuffer.append(strB);
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearchV2$BusRouteQuery) ((a) this).b).getMode());
        stringBuffer.append(sb.toString());
        stringBuffer.append("&nightflag=");
        stringBuffer.append(((RouteSearchV2$BusRouteQuery) ((a) this).b).getNightFlag());
        stringBuffer.append("&show_fields=");
        stringBuffer.append(j.a(((RouteSearchV2$BusRouteQuery) ((a) this).b).getShowFields()));
        String originPoiId = ((RouteSearchV2$BusRouteQuery) ((a) this).b).getOriginPoiId();
        if (!TextUtils.isEmpty(originPoiId)) {
            stringBuffer.append("&originpoi=");
            stringBuffer.append(originPoiId);
        }
        String destinationPoiId = ((RouteSearchV2$BusRouteQuery) ((a) this).b).getDestinationPoiId();
        if (!TextUtils.isEmpty(destinationPoiId)) {
            stringBuffer.append("&destinationpoi=");
            stringBuffer.append(destinationPoiId);
        }
        String ad1 = ((RouteSearchV2$BusRouteQuery) ((a) this).b).getAd1();
        if (!TextUtils.isEmpty(ad1)) {
            stringBuffer.append("&ad1=");
            stringBuffer.append(ad1);
        }
        String ad2 = ((RouteSearchV2$BusRouteQuery) ((a) this).b).getAd2();
        if (!TextUtils.isEmpty(ad2)) {
            stringBuffer.append("&ad2=");
            stringBuffer.append(ad2);
        }
        String date = ((RouteSearchV2$BusRouteQuery) ((a) this).b).getDate();
        if (!TextUtils.isEmpty(date)) {
            stringBuffer.append("&date=");
            stringBuffer.append(date);
        }
        String time = ((RouteSearchV2$BusRouteQuery) ((a) this).b).getTime();
        if (!TextUtils.isEmpty(time)) {
            stringBuffer.append("&time=");
            stringBuffer.append(time);
        }
        stringBuffer.append("&AlternativeRoute=");
        stringBuffer.append(((RouteSearchV2$BusRouteQuery) ((a) this).b).getAlternativeRoute());
        stringBuffer.append("&multiexport=");
        stringBuffer.append(((RouteSearchV2$BusRouteQuery) ((a) this).b).getMultiExport());
        stringBuffer.append("&max_trans=");
        stringBuffer.append(((RouteSearchV2$BusRouteQuery) ((a) this).b).getMaxTrans());
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.c() + "/direction/transit/integrated?";
    }
}
