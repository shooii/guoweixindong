package defpackage;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class xb5 implements ValueAnimator$AnimatorUpdateListener {
    public final /* synthetic */ cc5 a;
    public final /* synthetic */ View b;

    public /* synthetic */ xb5(cc5 cc5Var, View view) {
        this.a = cc5Var;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        yb5.a(this.a, this.b, valueAnimator);
    }
}
