package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.route.DistanceResult;
import com.amap.api.services.route.DistanceSearch$DistanceQuery;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k extends b<DistanceSearch$DistanceQuery, DistanceResult> {
    private final String k;
    private final String l;
    private final String m;

    public k(Context context, DistanceSearch$DistanceQuery distanceSearch$DistanceQuery) {
        super(context, distanceSearch$DistanceQuery);
        this.k = "/distance?";
        this.l = "|";
        this.m = ",";
    }

    private static DistanceResult c(String str) throws AMapException {
        return r.l(str);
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
        List<LatLonPoint> origins = ((DistanceSearch$DistanceQuery) ((a) this).b).getOrigins();
        if (origins != null && origins.size() > 0) {
            stringBuffer.append("&origins=");
            int size = origins.size();
            for (int i = 0; i < size; i++) {
                LatLonPoint latLonPoint = origins.get(i);
                if (latLonPoint != null) {
                    double dA = j.a(latLonPoint.getLatitude());
                    stringBuffer.append(j.a(latLonPoint.getLongitude()));
                    stringBuffer.append(",");
                    stringBuffer.append(dA);
                    if (i < size) {
                        stringBuffer.append("|");
                    }
                }
            }
        }
        LatLonPoint destination = ((DistanceSearch$DistanceQuery) ((a) this).b).getDestination();
        if (destination != null) {
            double dA2 = j.a(destination.getLatitude());
            double dA3 = j.a(destination.getLongitude());
            stringBuffer.append("&destination=");
            stringBuffer.append(dA3);
            stringBuffer.append(",");
            stringBuffer.append(dA2);
        }
        stringBuffer.append("&type=");
        stringBuffer.append(((DistanceSearch$DistanceQuery) ((a) this).b).getType());
        if (TextUtils.isEmpty(((DistanceSearch$DistanceQuery) ((a) this).b).getExtensions())) {
            stringBuffer.append("&extensions=base");
        } else {
            stringBuffer.append("&extensions=");
            stringBuffer.append(((DistanceSearch$DistanceQuery) ((a) this).b).getExtensions());
        }
        stringBuffer.append("&output=json");
        if (((DistanceSearch$DistanceQuery) ((a) this).b).getType() == 1) {
            stringBuffer.append("&strategy=");
            stringBuffer.append(((DistanceSearch$DistanceQuery) ((a) this).b).getMode());
        }
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.a() + "/distance?";
    }
}
