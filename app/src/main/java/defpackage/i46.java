package defpackage;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class i46 implements Runnable {
    public final /* synthetic */ LifecycleCallback a;
    public final /* synthetic */ String b;
    public final /* synthetic */ b86 c;

    public i46(b86 b86Var, LifecycleCallback lifecycleCallback, String str) {
        this.c = b86Var;
        this.a = lifecycleCallback;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        b86 b86Var = this.c;
        if (b86.O1(b86Var) > 0) {
            LifecycleCallback lifecycleCallback = this.a;
            if (b86.P1(b86Var) != null) {
                bundle = b86.P1(b86Var).getBundle(this.b);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (b86.O1(this.c) >= 2) {
            this.a.j();
        }
        if (b86.O1(this.c) >= 3) {
            this.a.h();
        }
        if (b86.O1(this.c) >= 4) {
            this.a.k();
        }
        if (b86.O1(this.c) >= 5) {
            this.a.g();
        }
    }
}
