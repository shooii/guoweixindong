package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$f0 extends WeakReference implements dr2$e0 {
    public final dr2$i a;

    public dr2$f0(ReferenceQueue referenceQueue, Object obj, dr2$i dr2_i) {
        super(obj, referenceQueue);
        this.a = dr2_i;
    }

    @Override // defpackage.dr2$e0
    public dr2$i a() {
        return this.a;
    }

    @Override // defpackage.dr2$e0
    public dr2$e0 b(ReferenceQueue referenceQueue, dr2$i dr2_i) {
        return new dr2$f0(referenceQueue, get(), dr2_i);
    }
}
