package com.amap.api.mapcore2d;

import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;
import com.amap.api.maps2d.CameraUpdate;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ce$4 implements View$OnTouchListener {
    final /* synthetic */ ce a;

    public ce$4(ce ceVar) {
        this.a = ceVar;
    }

    @Override // android.view.View$OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (ce.c(this.a).getZoomLevel() <= ce.c(this.a).getMinZoomLevel()) {
            return false;
        }
        if (motionEvent.getAction() == 0) {
            ce.b(this.a).setImageBitmap(ce.j(this.a));
        } else if (motionEvent.getAction() == 1) {
            ce.b(this.a).setImageBitmap(ce.a(this.a));
            try {
                ce.c(this.a).animateCamera(new CameraUpdate(m.c()));
            } catch (RemoteException e) {
                cm.a(e, "ZoomControllerView", "onTouch");
            }
        }
        return false;
    }
}
