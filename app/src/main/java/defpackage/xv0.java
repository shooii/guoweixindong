package defpackage;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import androidx.media3.ui.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class xv0 implements ValueAnimator$AnimatorUpdateListener {
    public final /* synthetic */ b a;

    public /* synthetic */ xv0(b bVar) {
        this.a = bVar;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        b.c(this.a, valueAnimator);
    }
}
