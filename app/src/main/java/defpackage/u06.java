package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class u06 implements Runnable {
    public final /* synthetic */ ReferenceQueue a;
    public final /* synthetic */ Set b;

    public /* synthetic */ u06(ReferenceQueue referenceQueue, Set set) {
        this.a = referenceQueue;
        this.b = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ReferenceQueue referenceQueue = this.a;
        while (!this.b.isEmpty()) {
            try {
                ((z76) referenceQueue.remove()).a();
            } catch (InterruptedException unused) {
            }
        }
    }
}
