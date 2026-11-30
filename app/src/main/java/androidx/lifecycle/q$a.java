package androidx.lifecycle;

import android.os.Bundle;
import defpackage.qb4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q$a {
    public /* synthetic */ q$a(ts0 ts0Var) {
        this();
    }

    public final q a(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            return new q();
        }
        ClassLoader classLoader = q.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        return new q(qb4.g(qb4.a(bundle)));
    }

    public q$a() {
    }
}
