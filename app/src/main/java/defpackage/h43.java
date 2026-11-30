package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class h43 {
    public Activity a;
    public i43 b;
    public n43 c;
    public final Handler d = new Handler(Looper.getMainLooper());

    public h43(Activity activity) {
        this.a = activity;
    }

    public static /* synthetic */ void a(h43 h43Var) {
        h43Var.g();
    }

    public static /* synthetic */ void b(h43 h43Var) {
        h43Var.h();
    }

    public static /* bridge */ /* synthetic */ void c(h43 h43Var) {
        h43Var.e();
    }

    public static /* bridge */ /* synthetic */ void d(h43 h43Var) {
        h43Var.j();
    }

    public final void e() {
        this.d.post(new g43(this));
    }

    public boolean f(Context context) {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        Network activeNetwork = connectivityManager.getActiveNetwork();
        return activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null && networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16);
    }

    public final /* synthetic */ void g() {
        n43 n43Var;
        Activity activity = this.a;
        if (activity == null || activity.isFinishing() || this.a.isDestroyed() || (n43Var = this.c) == null) {
            return;
        }
        n43Var.e(this.a);
    }

    public final /* synthetic */ void h() {
        n43 n43Var;
        Activity activity = this.a;
        if (activity == null || activity.isFinishing() || this.a.isDestroyed() || (n43Var = this.c) == null) {
            return;
        }
        n43Var.h(this.a);
    }

    public void i() {
        Activity activity;
        try {
            i43 i43Var = this.b;
            if (i43Var != null) {
                i43Var.c();
                this.b = null;
            }
            n43 n43Var = this.c;
            if (n43Var == null || (activity = this.a) == null) {
                return;
            }
            n43Var.d(activity);
            this.c = null;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void j() {
        this.d.post(new f43(this));
    }

    public void k() {
        n43 n43Var = new n43();
        this.c = n43Var;
        n43Var.c(this.a);
        if (f(this.a)) {
            e();
        } else {
            j();
        }
        i43 i43Var = new i43(this.a, new h43$a(this));
        this.b = i43Var;
        i43Var.b();
    }
}
