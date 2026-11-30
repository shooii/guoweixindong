package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y81$d extends y81 implements Serializable {
    static final y81$d INSTANCE = new y81$d();
    private static final long serialVersionUID = 1;

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // defpackage.y81
    public boolean doEquivalent(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.y81
    public int doHash(Object obj) {
        return System.identityHashCode(obj);
    }
}
