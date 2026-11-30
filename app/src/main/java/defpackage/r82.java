package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r82 {
    public final Context a;
    public Runnable e;
    public boolean f;
    public boolean c = false;
    public final BroadcastReceiver b = new r82$b(this, null);
    public Handler d = new Handler();

    public r82(Context context, Runnable runnable) {
        this.a = context;
        this.e = runnable;
    }

    public static /* synthetic */ Handler a(r82 r82Var) {
        return r82Var.d;
    }

    public static /* synthetic */ void b(r82 r82Var, boolean z) {
        r82Var.f(z);
    }

    public void c() {
        e();
        if (this.f) {
            this.d.postDelayed(this.e, 300000L);
        }
    }

    public void d() {
        e();
        i();
    }

    public final void e() {
        this.d.removeCallbacksAndMessages(null);
    }

    public final void f(boolean z) {
        this.f = z;
        if (this.c) {
            c();
        }
    }

    public final void g() {
        if (this.c) {
            return;
        }
        this.a.registerReceiver(this.b, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.c = true;
    }

    public void h() {
        g();
        c();
    }

    public final void i() {
        if (this.c) {
            this.a.unregisterReceiver(this.b);
            this.c = false;
        }
    }
}
