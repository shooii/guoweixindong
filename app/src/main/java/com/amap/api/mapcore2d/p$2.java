package com.amap.api.mapcore2d;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;
import com.amap.api.maps2d.CameraUpdate;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.CameraPosition;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p$2 implements View$OnTouchListener {
    final /* synthetic */ p a;

    public p$2(p pVar) {
        this.a = pVar;
    }

    @Override // android.view.View$OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p.b(this.a).setImageBitmap(p.a(this.a));
            return false;
        }
        if (motionEvent.getAction() != 1) {
            return false;
        }
        try {
            p.b(this.a).setImageBitmap(p.c(this.a));
            CameraPosition cameraPosition = p.d(this.a).getCameraPosition();
            p.d(this.a).animateCamera(new CameraUpdate(m.a(new CameraPosition(cameraPosition.target, cameraPosition.zoom, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED))));
            return false;
        } catch (Exception e) {
            cm.a(e, "CompassView", "onTouch");
            return false;
        }
    }
}
