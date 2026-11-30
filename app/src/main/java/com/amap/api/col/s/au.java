package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.RouteSearch$TruckRouteQuery;
import com.amap.api.services.route.TruckRouteRestult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class au extends b<RouteSearch$TruckRouteQuery, TruckRouteRestult> {
    private final String k;
    private final String l;
    private final String m;

    public au(Context context, RouteSearch$TruckRouteQuery routeSearch$TruckRouteQuery) {
        super(context, routeSearch$TruckRouteQuery);
        this.k = "/direction/truck?";
        this.l = "|";
        this.m = ",";
    }

    private static TruckRouteRestult c(String str) throws AMapException {
        return r.m(str);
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
        if (((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(j.a(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
            if (!r.i(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(j.a(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getTo()));
            if (!r.i(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getDestinationPoiID());
            }
            if (!r.i(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getOriginType());
            }
            if (!r.i(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getDestinationType())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getDestinationType());
            }
            if (!r.i(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getPlateProvince())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getPlateProvince());
            }
            if (!r.i(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getFromAndTo().getPlateNumber());
            }
        }
        stringBuffer.append("&strategy=");
        stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getMode());
        if (((RouteSearch$TruckRouteQuery) ((a) this).b).hasPassPoint()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getPassedPointStr());
        }
        stringBuffer.append("&size=");
        stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getTruckSize());
        stringBuffer.append("&height=");
        stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getTruckHeight());
        stringBuffer.append("&width=");
        stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getTruckWidth());
        stringBuffer.append("&load=");
        stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getTruckLoad());
        stringBuffer.append("&weight=");
        stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getTruckWeight());
        stringBuffer.append("&axis=");
        stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getTruckAxis());
        if (TextUtils.isEmpty(((RouteSearch$TruckRouteQuery) ((a) this).b).getExtensions())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((RouteSearch$TruckRouteQuery) ((a) this).b).getExtensions());
        }
        stringBuffer.append("&output=json");
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.b() + "/direction/truck?";
    }
}
