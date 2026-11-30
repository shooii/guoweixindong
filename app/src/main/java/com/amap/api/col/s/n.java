package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRouteResult;
import com.amap.api.services.route.RouteSearch$DriveRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n extends b<RouteSearch$DriveRouteQuery, DriveRouteResult> {
    public n(Context context, RouteSearch$DriveRouteQuery routeSearch$DriveRouteQuery) {
        super(context, routeSearch$DriveRouteQuery);
    }

    private static DriveRouteResult c(String str) throws AMapException {
        return r.c(str);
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
        if (((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(j.a(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
            if (!r.i(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(j.a(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getTo()));
            if (!r.i(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getDestinationPoiID());
            }
            if (!r.i(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getOriginType());
            }
            if (!r.i(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getDestinationType())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getDestinationType());
            }
            if (!r.i(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getPlateProvince())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getPlateProvince());
            }
            if (!r.i(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getFromAndTo().getPlateNumber());
            }
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getMode());
        stringBuffer.append(sb.toString());
        if (TextUtils.isEmpty(((RouteSearch$DriveRouteQuery) ((a) this).b).getExtensions())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getExtensions());
        }
        stringBuffer.append("&ferry=");
        stringBuffer.append(!((RouteSearch$DriveRouteQuery) ((a) this).b).isUseFerry() ? 1 : 0);
        stringBuffer.append("&cartype=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getCarType());
        stringBuffer.append(sb2.toString());
        if (((RouteSearch$DriveRouteQuery) ((a) this).b).hasPassPoint()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getPassedPointStr());
        }
        if (((RouteSearch$DriveRouteQuery) ((a) this).b).hasAvoidpolygons()) {
            stringBuffer.append("&avoidpolygons=");
            stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getAvoidpolygonsStr());
        }
        if (((RouteSearch$DriveRouteQuery) ((a) this).b).hasAvoidRoad()) {
            stringBuffer.append("&avoidroad=");
            stringBuffer.append(b.b(((RouteSearch$DriveRouteQuery) ((a) this).b).getAvoidRoad()));
        }
        stringBuffer.append("&output=json&geometry=false");
        if (((RouteSearch$DriveRouteQuery) ((a) this).b).getExclude() != null) {
            stringBuffer.append("&exclude=");
            stringBuffer.append(((RouteSearch$DriveRouteQuery) ((a) this).b).getExclude());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.a() + "/direction/driving?";
    }
}
