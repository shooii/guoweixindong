package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.util.Log;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qu0$e extends AnimatorListenerAdapter {
    public final /* synthetic */ qu0 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ sk4$c d;
    public final /* synthetic */ qu0$a e;

    public qu0$e(qu0 qu0Var, View view, boolean z, sk4$c sk4_c, qu0$a qu0_a) {
        this.a = qu0Var;
        this.b = view;
        this.c = z;
        this.d = sk4_c;
        this.e = qu0_a;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        animator.getClass();
        this.a.o().endViewTransition(this.b);
        if (this.c) {
            sk4$c$b sk4_c_bF = this.d.f();
            View view = this.b;
            view.getClass();
            sk4_c_bF.applyState(view);
        }
        this.e.a();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Animator from operation " + this.d + " has ended.");
        }
    }
}
