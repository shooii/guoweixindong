package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.media3.ui.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bv3$c extends AnimatorListenerAdapter {
    public final /* synthetic */ c a;
    public final /* synthetic */ bv3 b;

    public bv3$c(bv3 bv3Var, c cVar) {
        this.b = bv3Var;
        this.a = cVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        bv3.u(this.b, 1);
        if (bv3.v(this.b)) {
            this.a.post(bv3.x(this.b));
            bv3.w(this.b, false);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator) {
        bv3.u(this.b, 3);
    }
}
