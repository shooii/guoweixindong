package androidx.lifecycle;

import android.app.Activity;
import android.os.Bundle;
import defpackage.o71;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n$c extends o71 {
    final /* synthetic */ n this$0;

    public n$c(n nVar) {
        this.this$0 = nVar;
    }

    @Override // defpackage.o71, android.app.Application$ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // defpackage.o71, android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        this.this$0.c();
    }

    @Override // android.app.Application$ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        n$a.a(activity, new n$c$a(this.this$0));
    }

    @Override // defpackage.o71, android.app.Application$ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        this.this$0.f();
    }
}
