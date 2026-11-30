package defpackage;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class dr2$d extends WeakReference implements dr2$i {
    public final int a;

    public dr2$d(ReferenceQueue referenceQueue, Object obj, int i) {
        super(obj, referenceQueue);
        this.a = i;
    }

    @Override // defpackage.dr2$i
    public final int b() {
        return this.a;
    }

    public dr2$i c() {
        return null;
    }

    @Override // defpackage.dr2$i
    public final Object getKey() {
        return get();
    }
}
