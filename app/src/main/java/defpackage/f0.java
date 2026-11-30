package defpackage;

import java.util.Collections;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class f0 extends dn3 {
    static final f0 INSTANCE = new f0();
    private static final long serialVersionUID = 0;

    private f0() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public static <T> dn3 withType() {
        return INSTANCE;
    }

    @Override // defpackage.dn3
    public Set<Object> asSet() {
        return Collections.EMPTY_SET;
    }

    @Override // defpackage.dn3
    public boolean equals(@CheckForNull Object obj) {
        return obj == this;
    }

    @Override // defpackage.dn3
    public Object get() {
        throw new IllegalStateException("Optional.get() cannot be called on an absent value");
    }

    @Override // defpackage.dn3
    public int hashCode() {
        return 2040732332;
    }

    @Override // defpackage.dn3
    public boolean isPresent() {
        return false;
    }

    @Override // defpackage.dn3
    public Object or(mr4 mr4Var) {
        return fw3.o(mr4Var.get(), "use Optional.orNull() instead of a Supplier that returns null");
    }

    @Override // defpackage.dn3
    @CheckForNull
    public Object orNull() {
        return null;
    }

    @Override // defpackage.dn3
    public String toString() {
        return "Optional.absent()";
    }

    @Override // defpackage.dn3
    public <V> dn3 transform(uv1 uv1Var) {
        fw3.n(uv1Var);
        return dn3.absent();
    }

    @Override // defpackage.dn3
    public dn3 or(dn3 dn3Var) {
        return (dn3) fw3.n(dn3Var);
    }

    @Override // defpackage.dn3
    public Object or(Object obj) {
        return fw3.o(obj, "use Optional.orNull() instead of Optional.or(null)");
    }
}
