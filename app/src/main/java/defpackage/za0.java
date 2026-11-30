package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class za0 {
    public final ReferenceQueue a = new ReferenceQueue();
    public final Set b = Collections.synchronizedSet(new HashSet());

    public static za0 a() {
        za0 za0Var = new za0();
        za0Var.b(za0Var, new mv5());
        Thread thread = new Thread(new u06(za0Var.a, za0Var.b), "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return za0Var;
    }

    public za0$a b(Object obj, Runnable runnable) {
        z76 z76Var = new z76(obj, this.a, this.b, runnable, null);
        this.b.add(z76Var);
        return z76Var;
    }
}
