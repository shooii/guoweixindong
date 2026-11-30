package com.amap.api.mapcore2d;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bc$2 implements ValueAnimator$AnimatorUpdateListener {
    final /* synthetic */ bc a;

    public bc$2(bc bcVar) {
        this.a = bcVar;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        try {
            if (bc.b(this.a) != null) {
                LatLng latLng = (LatLng) valueAnimator.getAnimatedValue();
                bc.b(this.a).setCenter(latLng);
                bc.c(this.a).setPosition(latLng);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
