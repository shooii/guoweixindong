package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv3$h extends AnimatorListenerAdapter {
    public final /* synthetic */ bv3 a;

    public bv3$h(bv3 bv3Var) {
        this.a = bv3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (bv3.p(this.a) != null) {
            bv3.p(this.a).setVisibility(4);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (bv3.y(this.a) != null) {
            bv3.y(this.a).setVisibility(0);
            bv3.y(this.a).setTranslationX(bv3.y(this.a).getWidth());
            bv3.y(this.a).scrollTo(bv3.y(this.a).getWidth(), 0);
        }
    }
}
