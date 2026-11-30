package defpackage;

import android.media.metrics.NetworkEvent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class su2 implements Runnable {
    public final /* synthetic */ uu2 a;
    public final /* synthetic */ NetworkEvent b;

    public /* synthetic */ su2(uu2 uu2Var, NetworkEvent networkEvent) {
        this.a = uu2Var;
        this.b = networkEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uu2.A0(this.a, this.b);
    }
}
