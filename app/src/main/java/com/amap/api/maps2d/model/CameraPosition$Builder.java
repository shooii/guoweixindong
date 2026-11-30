package com.amap.api.maps2d.model;

import android.util.Log;
import com.amap.api.mapcore2d.cm;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class CameraPosition$Builder {
    private LatLng a;
    private float b;
    private float c;
    private float d;

    public CameraPosition$Builder(CameraPosition cameraPosition) {
        target(cameraPosition.target).bearing(cameraPosition.bearing).tilt(cameraPosition.tilt).zoom(cameraPosition.zoom);
    }

    public CameraPosition$Builder bearing(float f) {
        this.d = f;
        return this;
    }

    public CameraPosition build() {
        try {
            if (this.a != null) {
                return new CameraPosition(this.a, this.b, this.c, this.d);
            }
            Log.w("CameraPosition", "target is null");
            return null;
        } catch (Throwable th) {
            cm.a(th, "CameraPosition", "build");
            return null;
        }
    }

    public CameraPosition$Builder target(LatLng latLng) {
        this.a = latLng;
        return this;
    }

    public CameraPosition$Builder tilt(float f) {
        this.c = f;
        return this;
    }

    public CameraPosition$Builder zoom(float f) {
        this.b = f;
        return this;
    }

    public CameraPosition$Builder() {
    }
}
