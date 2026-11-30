package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fl3$g$a implements OnBackAnimationCallback {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ ev1 c;
    public final /* synthetic */ ev1 d;

    public fl3$g$a(Function1 function1, Function1 function2, ev1 ev1Var, ev1 ev1Var2) {
        this.a = function1;
        this.b = function2;
        this.c = ev1Var;
        this.d = ev1Var2;
    }

    public void onBackCancelled() {
        this.d.invoke();
    }

    public void onBackInvoked() {
        this.c.invoke();
    }

    public void onBackProgressed(BackEvent backEvent) {
        backEvent.getClass();
        this.b.invoke(new am(backEvent));
    }

    public void onBackStarted(BackEvent backEvent) {
        backEvent.getClass();
        this.a.invoke(new am(backEvent));
    }
}
