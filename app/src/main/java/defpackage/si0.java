package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class si0 implements he4 {
    public final AtomicReference a;

    public si0(he4 he4Var) {
        he4Var.getClass();
        this.a = new AtomicReference(he4Var);
    }

    @Override // defpackage.he4
    public Iterator iterator() {
        he4 he4Var = (he4) this.a.getAndSet(null);
        if (he4Var != null) {
            return he4Var.iterator();
        }
        uk5.a("This sequence can be consumed only once.");
        return null;
    }
}
