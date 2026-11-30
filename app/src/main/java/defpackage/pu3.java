package defpackage;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class pu3 implements ValueAnimator$AnimatorUpdateListener {
    public final /* synthetic */ bv3 a;

    public /* synthetic */ pu3(bv3 bv3Var) {
        this.a = bv3Var;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        bv3.f(this.a, valueAnimator);
    }
}
