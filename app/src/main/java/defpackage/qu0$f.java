package defpackage;

import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Animation$AnimationListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qu0$f implements Animation$AnimationListener {
    public final /* synthetic */ sk4$c a;
    public final /* synthetic */ qu0 b;
    public final /* synthetic */ View c;
    public final /* synthetic */ qu0$a d;

    public qu0$f(sk4$c sk4_c, qu0 qu0Var, View view, qu0$a qu0_a) {
        this.a = sk4_c;
        this.b = qu0Var;
        this.c = view;
        this.d = qu0_a;
    }

    public static void a(qu0 qu0Var, View view, qu0$a qu0_a) {
        qu0Var.getClass();
        qu0_a.getClass();
        qu0Var.o().endViewTransition(view);
        qu0_a.a();
    }

    @Override // android.view.animation.Animation$AnimationListener
    public void onAnimationEnd(Animation animation) {
        animation.getClass();
        this.b.o().post(new ru0(this.b, this.c, this.d));
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.a + " has ended.");
        }
    }

    @Override // android.view.animation.Animation$AnimationListener
    public void onAnimationRepeat(Animation animation) {
        animation.getClass();
    }

    @Override // android.view.animation.Animation$AnimationListener
    public void onAnimationStart(Animation animation) {
        animation.getClass();
        if (qt1.G0(2)) {
            Log.v("FragmentManager", "Animation from operation " + this.a + " has reached onAnimationStart.");
        }
    }
}
