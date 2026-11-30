package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class z76 extends PhantomReference implements za0$a {
    public final Set a;
    public final Runnable b;

    public /* synthetic */ z76(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, q46 q46Var) {
        super(obj, referenceQueue);
        this.a = set;
        this.b = runnable;
    }

    @Override // defpackage.za0$a
    public final void a() {
        if (this.a.remove(this)) {
            clear();
            this.b.run();
        }
    }
}
