package defpackage;

import android.app.Activity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class w85 implements Runnable {
    public final /* synthetic */ a95 a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ w85(a95 a95Var, Activity activity) {
        this.a = a95Var;
        this.b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a95.c(this.a, this.b);
    }
}
