package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class et4 implements Runnable {
    public final /* synthetic */ ft4 a;
    public final /* synthetic */ AtomicReference b;

    public /* synthetic */ et4(ft4 ft4Var, AtomicReference atomicReference) {
        this.a = ft4Var;
        this.b = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ft4.b(this.a, this.b);
    }
}
