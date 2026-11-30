package com.amap.api.maps2d.model;

import android.util.Log;
import com.amap.api.mapcore2d.cm;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class LatLngBounds$Builder {
    private double a = Double.POSITIVE_INFINITY;
    private double b = Double.NEGATIVE_INFINITY;
    private double c = Double.NaN;
    private double d = Double.NaN;

    private boolean a(double d) {
        double d2 = this.c;
        double d3 = this.d;
        if (d2 <= d3) {
            return d2 <= d && d <= d3;
        }
        return d2 <= d || d <= d3;
    }

    public LatLngBounds build() {
        try {
            if (Double.isNaN(this.c)) {
                Log.w("LatLngBounds", "no included points");
                return null;
            }
            double d = this.c;
            double d2 = this.d;
            if (d > d2) {
                this.c = d2;
                this.d = d;
            }
            double d3 = this.a;
            double d4 = this.b;
            if (d3 > d4) {
                this.a = d4;
                this.b = d3;
            }
            return new LatLngBounds(new LatLng(this.a, this.c), new LatLng(this.b, this.d));
        } catch (Throwable th) {
            cm.a(th, "LatLngBounds", "build");
            return null;
        }
    }

    public LatLngBounds$Builder include(LatLng latLng) {
        if (latLng != null) {
            this.a = Math.min(this.a, latLng.latitude);
            this.b = Math.max(this.b, latLng.latitude);
            double d = latLng.longitude;
            if (Double.isNaN(this.c)) {
                this.c = d;
                this.d = d;
                return this;
            }
            if (!a(d)) {
                if (LatLngBounds.a(this.c, d) < LatLngBounds.b(this.d, d)) {
                    this.c = d;
                    return this;
                }
                this.d = d;
            }
        }
        return this;
    }
}
