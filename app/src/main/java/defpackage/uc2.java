package defpackage;

import androidx.lifecycle.l;
import androidx.room.e;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uc2 {
    public final Set a = Collections.newSetFromMap(new IdentityHashMap());
    public final v84 b;

    public uc2(v84 v84Var) {
        this.b = v84Var;
    }

    public l a(String[] strArr, boolean z, Callable callable) {
        return new e(this.b, this, z, callable, strArr);
    }

    public void b(l lVar) {
        this.a.add(lVar);
    }

    public void c(l lVar) {
        this.a.remove(lVar);
    }
}
