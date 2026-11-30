package com.amap.api.mapcore2d;

import android.location.Location;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ap$2 implements View$OnTouchListener {
    final /* synthetic */ ap a;

    public ap$2(ap apVar) {
        this.a = apVar;
    }

    @Override // android.view.View$OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!ap.a(this.a)) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            ap.c(this.a).setImageBitmap(ap.b(this.a));
        } else if (motionEvent.getAction() == 1) {
            try {
                ap.c(this.a).setImageBitmap(ap.d(this.a));
                ap.e(this.a).setMyLocationEnabled(true);
                Location myLocation = ap.e(this.a).getMyLocation();
                if (myLocation == null) {
                    return false;
                }
                LatLng latLng = new LatLng(myLocation.getLatitude(), myLocation.getLongitude());
                ap.e(this.a).showMyLocationOverlay(myLocation);
                ap.e(this.a).moveCamera(new CameraUpdate(m.a(latLng, ap.e(this.a).getZoomLevel())));
            } catch (Exception e) {
                cm.a(e, "LocationView", "onTouch");
            }
        }
        return false;
    }
}
