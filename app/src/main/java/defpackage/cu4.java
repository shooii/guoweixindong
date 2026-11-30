package defpackage;

import androidx.camera.view.c$a;
import androidx.camera.view.d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class cu4 implements Runnable {
    public final /* synthetic */ d a;
    public final /* synthetic */ wt4 b;
    public final /* synthetic */ c$a c;

    public /* synthetic */ cu4(d dVar, wt4 wt4Var, c$a c_a) {
        this.a = dVar;
        this.b = wt4Var;
        this.c = c_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.j(this.a, this.b, this.c);
    }
}
