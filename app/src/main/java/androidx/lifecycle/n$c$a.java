package androidx.lifecycle;

import android.app.Activity;
import defpackage.o71;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n$c$a extends o71 {
    final /* synthetic */ n this$0;

    public n$c$a(n nVar) {
        this.this$0 = nVar;
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPostResumed(Activity activity) {
        activity.getClass();
        this.this$0.d();
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPostStarted(Activity activity) {
        activity.getClass();
        this.this$0.e();
    }
}
