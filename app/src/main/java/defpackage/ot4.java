package defpackage;

import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ot4 implements Runnable {
    public final /* synthetic */ yj0 a;
    public final /* synthetic */ Surface b;

    public /* synthetic */ ot4(yj0 yj0Var, Surface surface) {
        this.a = yj0Var;
        this.b = surface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        wt4.e(this.a, this.b);
    }
}
