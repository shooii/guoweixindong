package defpackage;

import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tu5 implements Runnable {
    public final lu5 a;
    public final /* synthetic */ wu5 b;

    public tu5(wu5 wu5Var, lu5 lu5Var) {
        this.b = wu5Var;
        this.a = lu5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.b.b) {
            hi0 hi0VarB = this.a.b();
            boolean zD = hi0VarB.d();
            wu5 wu5Var = this.b;
            if (zD) {
                wu5Var.a.startActivityForResult(GoogleApiActivity.a(wu5Var.b(), (PendingIntent) ew3.k(hi0VarB.c()), this.a.a(), false), 1);
                return;
            }
            if (wu5Var.e.b(wu5Var.b(), hi0VarB.a(), null) != null) {
                wu5 wu5Var2 = this.b;
                wu5Var2.e.v(wu5Var2.b(), wu5Var2.a, hi0VarB.a(), 2, this.b);
                return;
            }
            int iA = hi0VarB.a();
            wu5 wu5Var3 = this.b;
            if (iA != 18) {
                wu5.q(wu5Var3, hi0VarB, this.a.a());
                return;
            }
            Dialog dialogQ = wu5Var3.e.q(wu5Var3.b(), wu5Var3);
            wu5 wu5Var4 = this.b;
            wu5Var4.e.r(wu5Var4.b().getApplicationContext(), new pu5(this, dialogQ));
        }
    }
}
