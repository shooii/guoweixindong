package com.amap.api.col.s;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ak$a {
    LatLonPoint a;
    double b;

    public ak$a(double d, double d2, double d3) {
        this.a = null;
        this.b = 0.0d;
        this.a = new LatLonPoint(d, d2);
        this.b = d3;
    }

    public final boolean a(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ak$a.class == obj.getClass()) {
            LatLonPoint latLonPoint = this.a;
            ak$a ak_a = (ak$a) obj;
            LatLonPoint latLonPoint2 = ak_a.a;
            if (latLonPoint == latLonPoint2) {
                return true;
            }
            if (latLonPoint != null && j.a(latLonPoint, latLonPoint2) <= ak_a.b) {
                return true;
            }
        }
        return false;
    }
}
