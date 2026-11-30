package defpackage;

import android.view.Surface;
import androidx.camera.view.e;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class jy4 implements Runnable {
    public final /* synthetic */ e a;
    public final /* synthetic */ Surface b;
    public final /* synthetic */ yl2 c;
    public final /* synthetic */ wt4 d;

    public /* synthetic */ jy4(e eVar, Surface surface, yl2 yl2Var, wt4 wt4Var) {
        this.a = eVar;
        this.b = surface;
        this.c = yl2Var;
        this.d = wt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e.k(this.a, this.b, this.c, this.d);
    }
}
