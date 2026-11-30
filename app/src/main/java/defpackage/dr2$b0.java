package defpackage;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dr2$b0 extends dr2$d implements dr2$d0 {
    public volatile dr2$e0 b;

    public dr2$b0(ReferenceQueue referenceQueue, Object obj, int i) {
        super(referenceQueue, obj, i);
        this.b = dr2.unsetWeakValueReference();
    }

    public static /* synthetic */ dr2$e0 d(dr2$b0 dr2_b0) {
        return dr2_b0.b;
    }

    public static /* synthetic */ dr2$e0 e(dr2$b0 dr2_b0, dr2$e0 dr2_e0) {
        dr2_b0.b = dr2_e0;
        return dr2_e0;
    }

    @Override // defpackage.dr2$d0
    public final dr2$e0 a() {
        return this.b;
    }

    @Override // defpackage.dr2$i
    public final Object getValue() {
        return this.b.get();
    }
}
