package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class me5 implements Runnable {
    public final /* synthetic */ ne5$a a;
    public final /* synthetic */ AtomicBoolean b;

    public /* synthetic */ me5(ne5$a ne5_a, AtomicBoolean atomicBoolean) {
        this.a = ne5_a;
        this.b = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ne5$a.a(this.a, this.b);
    }
}
