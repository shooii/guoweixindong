package com.amap.api.mapcore2d;

import android.animation.TypeEvaluator;
import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bc$a implements TypeEvaluator {
    final /* synthetic */ bc a;

    public bc$a(bc bcVar) {
        this.a = bcVar;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f, Object obj, Object obj2) {
        LatLng latLng = (LatLng) obj;
        LatLng latLng2 = (LatLng) obj2;
        double d = latLng.latitude;
        double d2 = f;
        double d3 = d + ((latLng2.latitude - d) * d2);
        double d4 = latLng.longitude;
        return new LatLng(d3, d4 + (d2 * (latLng2.longitude - d4)));
    }
}
