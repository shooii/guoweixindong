package com.amap.api.maps2d;

import com.amap.api.mapcore2d.cg;
import com.amap.api.mapcore2d.ci;
import com.amap.api.mapcore2d.cj;
import com.amap.api.mapcore2d.cl;
import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CoordinateConverter {
    private CoordinateConverter$CoordType a = null;
    private LatLng b = null;

    public static boolean isAMapDataAvailable(double d, double d2) {
        return cl.a(d, d2);
    }

    public LatLng convert() {
        CoordinateConverter$CoordType coordinateConverter$CoordType = this.a;
        if (coordinateConverter$CoordType == null || this.b == null) {
            return null;
        }
        try {
            switch (CoordinateConverter$1.a[coordinateConverter$CoordType.ordinal()]) {
                case 1:
                    return cg.a(this.b);
                case 2:
                    return ci.a(this.b);
                case 3:
                case 4:
                case 5:
                case 6:
                    return this.b;
                case 7:
                    return cj.a(this.b);
                default:
                    return null;
            }
        } catch (Throwable th) {
            th.printStackTrace();
            return this.b;
        }
    }

    public CoordinateConverter coord(LatLng latLng) {
        this.b = latLng;
        return this;
    }

    public CoordinateConverter from(CoordinateConverter$CoordType coordinateConverter$CoordType) {
        this.a = coordinateConverter$CoordType;
        return this;
    }
}
