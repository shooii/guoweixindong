package defpackage;

import android.animation.Animator;
import android.animation.Animator$AnimatorListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qd4$b implements Animator$AnimatorListener {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ qd4 b;

    public qd4$b(qd4 qd4Var, Runnable runnable) {
        this.b = qd4Var;
        this.a = runnable;
    }

    @Override // android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        wn2.a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
        Runnable runnable = this.a;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator$AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
