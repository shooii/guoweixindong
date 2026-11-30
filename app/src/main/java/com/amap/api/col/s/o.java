package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRouteResultV2;
import com.amap.api.services.route.RouteSearchV2$DriveRouteQuery;
import com.amap.api.services.route.RouteSearchV2$NewEnergy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o extends b<RouteSearchV2$DriveRouteQuery, DriveRouteResultV2> {
    public o(Context context, RouteSearchV2$DriveRouteQuery routeSearchV2$DriveRouteQuery) {
        super(context, routeSearchV2$DriveRouteQuery);
    }

    private static DriveRouteResultV2 c(String str) throws AMapException {
        return r.d(str);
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
        if (((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(j.a(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getFrom()));
            if (!r.i(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&origin_id=");
                stringBuffer.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(j.a(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getTo()));
            if (!r.i(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destination_id=");
                stringBuffer.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getDestinationPoiID());
            }
            if (!r.i(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origin_type=");
                stringBuffer.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getOriginType());
            }
            if (!r.i(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&plate=");
                stringBuffer.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getFromAndTo().getPlateNumber());
            }
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getMode());
        stringBuffer.append(sb.toString());
        int showFields = ((RouteSearchV2$DriveRouteQuery) ((a) this).b).getShowFields();
        stringBuffer.append("&show_fields=");
        stringBuffer.append(j.a(showFields));
        RouteSearchV2$NewEnergy newEnergy = ((RouteSearchV2$DriveRouteQuery) ((a) this).b).getNewEnergy();
        if (newEnergy != null) {
            stringBuffer.append(newEnergy.buildParam());
            stringBuffer.append("&force_new_version=true");
        }
        stringBuffer.append("&ferry=");
        stringBuffer.append(!((RouteSearchV2$DriveRouteQuery) ((a) this).b).isUseFerry() ? 1 : 0);
        stringBuffer.append("&cartype=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getCarType());
        stringBuffer.append(sb2.toString());
        if (((RouteSearchV2$DriveRouteQuery) ((a) this).b).hasPassPoint()) {
            stringBuffer.append("&waypoints=");
            stringBuffer.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getPassedPointStr());
        }
        if (((RouteSearchV2$DriveRouteQuery) ((a) this).b).hasAvoidpolygons()) {
            stringBuffer.append("&avoidpolygons=");
            stringBuffer.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getAvoidpolygonsStr());
        }
        if (((RouteSearchV2$DriveRouteQuery) ((a) this).b).hasAvoidRoad()) {
            stringBuffer.append("&avoidroad=");
            stringBuffer.append(b.b(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getAvoidRoad()));
        }
        stringBuffer.append("&output=json&geometry=false");
        if (((RouteSearchV2$DriveRouteQuery) ((a) this).b).getExclude() != null) {
            stringBuffer.append("&exclude=");
            stringBuffer.append(((RouteSearchV2$DriveRouteQuery) ((a) this).b).getExclude());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.c() + "/direction/driving?";
    }
}
