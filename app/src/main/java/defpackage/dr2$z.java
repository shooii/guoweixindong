package defpackage;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dr2$z extends dr2$d implements dr2$i {
    public volatile Object b;

    public dr2$z(ReferenceQueue referenceQueue, Object obj, int i) {
        super(referenceQueue, obj, i);
        this.b = null;
    }

    public static /* synthetic */ Object d(dr2$z dr2_z) {
        return dr2_z.b;
    }

    public static /* synthetic */ Object e(dr2$z dr2_z, Object obj) {
        dr2_z.b = obj;
        return obj;
    }

    @Override // defpackage.dr2$i
    public final Object getValue() {
        return this.b;
    }

    public /* synthetic */ dr2$z(ReferenceQueue referenceQueue, Object obj, int i, dr2$a dr2_a) {
        this(referenceQueue, obj, i);
    }
}
