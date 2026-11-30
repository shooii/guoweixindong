package defpackage;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class l32 implements ValueAnimator$AnimatorUpdateListener {
    public final /* synthetic */ t32 a;
    public final /* synthetic */ View b;

    public /* synthetic */ l32(t32 t32Var, View view) {
        this.a = t32Var;
        this.b = view;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        t32.P1(this.a, this.b, valueAnimator);
    }
}
