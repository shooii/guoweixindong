package androidx.lifecycle;

import android.app.Activity;
import android.app.Application$ActivityLifecycleCallbacks;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n$a {
    public static final n$a a = new n$a();

    public static final void a(Activity activity, Application$ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks) {
        activity.getClass();
        application$ActivityLifecycleCallbacks.getClass();
        activity.registerActivityLifecycleCallbacks(application$ActivityLifecycleCallbacks);
    }
}
