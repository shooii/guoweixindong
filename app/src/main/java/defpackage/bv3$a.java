package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.media3.ui.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv3$a extends AnimatorListenerAdapter {
    public final /* synthetic */ bv3 a;

    public bv3$a(bv3 bv3Var) {
        this.a = bv3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (bv3.q(this.a) != null) {
            bv3.q(this.a).setVisibility(4);
        }
        if (bv3.r(this.a) != null) {
            bv3.r(this.a).setVisibility(4);
        }
        if (bv3.s(this.a) != null) {
            bv3.s(this.a).setVisibility(4);
        }
        if (bv3.t(this.a) != null) {
            bv3.t(this.a).setVisibility(4);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator) {
        if (!(bv3.n(this.a) instanceof b) || bv3.o(this.a)) {
            return;
        }
        ((b) bv3.n(this.a)).h(250L);
    }
}
