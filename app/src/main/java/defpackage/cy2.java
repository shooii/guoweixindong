package defpackage;

import androidx.camera.core.d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class cy2 implements Runnable {
    public final /* synthetic */ d a;
    public final /* synthetic */ n72$a b;

    public /* synthetic */ cy2(d dVar, n72$a n72_a) {
        this.a = dVar;
        this.b = n72_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.h(this.a, this.b);
    }
}
