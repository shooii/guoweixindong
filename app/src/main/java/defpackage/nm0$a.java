package defpackage;

import android.view.ScaleGestureDetector;
import android.view.ScaleGestureDetector$OnScaleGestureListener;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nm0$a implements ScaleGestureDetector$OnScaleGestureListener {
    public final /* synthetic */ nm0 a;

    public nm0$a(nm0 nm0Var) {
        this.a = nm0Var;
    }

    @Override // android.view.ScaleGestureDetector$OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (Float.isNaN(scaleFactor) || Float.isInfinite(scaleFactor)) {
            return false;
        }
        if (scaleFactor < BitmapDescriptorFactory.HUE_RED) {
            return true;
        }
        nm0.a(this.a).b(scaleFactor, scaleGestureDetector.getFocusX(), scaleGestureDetector.getFocusY());
        return true;
    }

    @Override // android.view.ScaleGestureDetector$OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector$OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }
}
