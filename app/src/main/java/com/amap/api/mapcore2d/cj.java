package com.amap.api.mapcore2d;

import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cj {
    public static LatLng a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        if (!cl.a(latLng.latitude, latLng.longitude)) {
            return latLng;
        }
        double[] dArrA = fy.a(latLng.longitude, latLng.latitude);
        return new LatLng(dArrA[1], dArrA[0]);
    }
}
