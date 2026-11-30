package defpackage;

import android.transition.Transition;
import android.transition.Transition$TransitionListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fu1$d implements Transition$TransitionListener {
    public final /* synthetic */ Runnable a;
    public final /* synthetic */ fu1 b;

    public fu1$d(fu1 fu1Var, Runnable runnable) {
        this.b = fu1Var;
        this.a = runnable;
    }

    @Override // android.transition.Transition$TransitionListener
    public void onTransitionEnd(Transition transition) {
        this.a.run();
    }

    @Override // android.transition.Transition$TransitionListener
    public void onTransitionCancel(Transition transition) {
    }

    @Override // android.transition.Transition$TransitionListener
    public void onTransitionPause(Transition transition) {
    }

    @Override // android.transition.Transition$TransitionListener
    public void onTransitionResume(Transition transition) {
    }

    @Override // android.transition.Transition$TransitionListener
    public void onTransitionStart(Transition transition) {
    }
}
