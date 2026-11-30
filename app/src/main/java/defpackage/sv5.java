package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sv5 implements Runnable {
    public final /* synthetic */ LifecycleCallback a;
    public final /* synthetic */ String b;
    public final /* synthetic */ z06 c;

    public sv5(z06 z06Var, LifecycleCallback lifecycleCallback, String str) {
        this.c = z06Var;
        this.a = lifecycleCallback;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        z06 z06Var = this.c;
        if (z06.d(z06Var) > 0) {
            LifecycleCallback lifecycleCallback = this.a;
            if (z06.e(z06Var) != null) {
                bundle = z06.e(z06Var).getBundle(this.b);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (z06.d(this.c) >= 2) {
            this.a.j();
        }
        if (z06.d(this.c) >= 3) {
            this.a.h();
        }
        if (z06.d(this.c) >= 4) {
            this.a.k();
        }
        if (z06.d(this.c) >= 5) {
            this.a.g();
        }
    }
}
