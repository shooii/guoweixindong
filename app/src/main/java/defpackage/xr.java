package defpackage;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import android.widget.ImageView;
import net.bitdynamic.bitdynamicapp.BleServices;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class xr implements ValueAnimator$AnimatorUpdateListener {
    public final /* synthetic */ ImageView a;

    public /* synthetic */ xr(ImageView imageView) {
        this.a = imageView;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        BleServices.f(this.a, valueAnimator);
    }
}
