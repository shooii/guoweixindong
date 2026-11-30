package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.route.DriveRoutePlanResult;
import com.amap.api.services.route.RouteSearch$DrivePlanQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m extends b<RouteSearch$DrivePlanQuery, DriveRoutePlanResult> {
    public m(Context context, RouteSearch$DrivePlanQuery routeSearch$DrivePlanQuery) {
        super(context, routeSearch$DrivePlanQuery);
    }

    private static DriveRoutePlanResult c(String str) throws AMapException {
        return r.n(str);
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
        if (((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo() != null) {
            stringBuffer.append("&origin=");
            stringBuffer.append(j.a(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getFrom()));
            if (!r.i(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getStartPoiID())) {
                stringBuffer.append("&originid=");
                stringBuffer.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getStartPoiID());
            }
            stringBuffer.append("&destination=");
            stringBuffer.append(j.a(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getTo()));
            if (!r.i(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getDestinationPoiID())) {
                stringBuffer.append("&destinationid=");
                stringBuffer.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getDestinationPoiID());
            }
            if (!r.i(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getOriginType())) {
                stringBuffer.append("&origintype=");
                stringBuffer.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getOriginType());
            }
            if (!r.i(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getDestinationType())) {
                stringBuffer.append("&destinationtype=");
                stringBuffer.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getDestinationType());
            }
            if (!r.i(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getPlateProvince())) {
                stringBuffer.append("&province=");
                stringBuffer.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getPlateProvince());
            }
            if (!r.i(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getPlateNumber())) {
                stringBuffer.append("&number=");
                stringBuffer.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getFromAndTo().getPlateNumber());
            }
        }
        if (((RouteSearch$DrivePlanQuery) ((a) this).b).getDestParentPoiID() != null) {
            stringBuffer.append("&parentid=");
            stringBuffer.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getDestParentPoiID());
        }
        stringBuffer.append("&strategy=");
        StringBuilder sb = new StringBuilder();
        sb.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getMode());
        stringBuffer.append(sb.toString());
        stringBuffer.append("&cartype=");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getCarType());
        stringBuffer.append(sb2.toString());
        stringBuffer.append("&firsttime=");
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getFirstTime());
        stringBuffer.append(sb3.toString());
        stringBuffer.append("&interval=");
        StringBuilder sb4 = new StringBuilder();
        sb4.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getInterval());
        stringBuffer.append(sb4.toString());
        stringBuffer.append("&count=");
        StringBuilder sb5 = new StringBuilder();
        sb5.append(((RouteSearch$DrivePlanQuery) ((a) this).b).getCount());
        stringBuffer.append(sb5.toString());
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.b() + "/etd/driving?";
    }
}
