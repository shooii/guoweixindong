package defpackage;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.DialogInterface$OnCancelListener;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class wu5 extends LifecycleCallback implements DialogInterface$OnCancelListener {
    public volatile boolean b;
    public final AtomicReference c;
    public final Handler d;
    public final ky1 e;

    public wu5(qk2 qk2Var, ky1 ky1Var) {
        super(qk2Var);
        this.c = new AtomicReference(null);
        this.d = new bv5(Looper.getMainLooper());
        this.e = ky1Var;
    }

    public static final int p(lu5 lu5Var) {
        if (lu5Var == null) {
            return -1;
        }
        return lu5Var.a();
    }

    public static /* bridge */ /* synthetic */ void q(wu5 wu5Var, hi0 hi0Var, int i) {
        wu5Var.l(hi0Var, i);
    }

    public static /* bridge */ /* synthetic */ void r(wu5 wu5Var) {
        wu5Var.o();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i, int i2, Intent intent) {
        lu5 lu5Var = (lu5) this.c.get();
        if (i != 1) {
            if (i == 2) {
                int iG = this.e.g(b());
                if (iG == 0) {
                    o();
                    return;
                } else {
                    if (lu5Var == null) {
                        return;
                    }
                    if (lu5Var.b().a() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i2 == -1) {
            o();
            return;
        } else if (i2 == 0) {
            if (lu5Var != null) {
                l(new hi0(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, lu5Var.b().toString()), p(lu5Var));
                return;
            }
            return;
        }
        if (lu5Var != null) {
            l(lu5Var.b(), lu5Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.c.set(bundle.getBoolean("resolving_error", false) ? new lu5(new hi0(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        lu5 lu5Var = (lu5) this.c.get();
        if (lu5Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", lu5Var.a());
        bundle.putInt("failed_status", lu5Var.b().a());
        bundle.putParcelable("failed_resolution", lu5Var.b().c());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.b = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.b = false;
    }

    public final void l(hi0 hi0Var, int i) {
        this.c.set(null);
        m(hi0Var, i);
    }

    public abstract void m(hi0 hi0Var, int i);

    public abstract void n();

    public final void o() {
        this.c.set(null);
        n();
    }

    @Override // android.content.DialogInterface$OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new hi0(13, null), p((lu5) this.c.get()));
    }

    public final void s(hi0 hi0Var, int i) {
        AtomicReference atomicReference;
        lu5 lu5Var = new lu5(hi0Var, i);
        do {
            atomicReference = this.c;
            if (gx3.a(atomicReference, (Object) null, lu5Var)) {
                this.d.post(new tu5(this, lu5Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
