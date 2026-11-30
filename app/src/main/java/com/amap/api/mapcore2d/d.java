package com.amap.api.mapcore2d;

import android.location.Location;
import com.amap.api.maps2d.LocationSource$OnLocationChangedListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
class d implements LocationSource$OnLocationChangedListener {
    Location a;
    private y b;

    public d(y yVar) {
        this.b = yVar;
    }

    @Override // com.amap.api.maps2d.LocationSource$OnLocationChangedListener
    public void onLocationChanged(Location location) {
        this.a = location;
        try {
            if (this.b.isMyLocationEnabled()) {
                this.b.showMyLocationOverlay(location);
            }
        } catch (Throwable th) {
            cm.a(th, "AMapOnLocationChangedListener", "onLocationChanged");
        }
    }
}
