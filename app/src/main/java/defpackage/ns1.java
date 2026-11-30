package defpackage;

import com.google.common.collect.p0;
import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ns1 extends gs1 implements Set {
    @Override // defpackage.gs1, defpackage.ls1
    public abstract Set delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(@CheckForNull Object obj) {
        return p0.a(this, obj);
    }

    public int standardHashCode() {
        return p0.d(this);
    }

    public boolean standardRemoveAll(Collection<?> collection) {
        return p0.i(this, (Collection) fw3.n(collection));
    }
}
