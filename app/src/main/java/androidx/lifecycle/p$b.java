package androidx.lifecycle;

import android.app.Activity;
import android.app.FragmentManager;
import defpackage.uk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p$b {
    public /* synthetic */ p$b(ts0 ts0Var) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Activity activity, g$a g_a) {
        activity.getClass();
        g_a.getClass();
        if (activity instanceof uk2) {
            g lifecycle = ((uk2) activity).getLifecycle();
            if (lifecycle instanceof j) {
                ((j) lifecycle).h(g_a);
            }
        }
    }

    public final void b(Activity activity) {
        activity.getClass();
        p$c.Companion.a(activity);
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new p(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }

    public p$b() {
    }
}
