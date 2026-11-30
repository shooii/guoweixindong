package defpackage;

import java.util.Collections;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sw3 extends dn3 {
    private static final long serialVersionUID = 0;
    private final Object reference;

    public sw3(Object obj) {
        this.reference = obj;
    }

    @Override // defpackage.dn3
    public Set<Object> asSet() {
        return Collections.singleton(this.reference);
    }

    @Override // defpackage.dn3
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof sw3) {
            return this.reference.equals(((sw3) obj).reference);
        }
        return false;
    }

    @Override // defpackage.dn3
    public Object get() {
        return this.reference;
    }

    @Override // defpackage.dn3
    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // defpackage.dn3
    public boolean isPresent() {
        return true;
    }

    @Override // defpackage.dn3
    public Object or(Object obj) {
        fw3.o(obj, "use Optional.orNull() instead of Optional.or(null)");
        return this.reference;
    }

    @Override // defpackage.dn3
    public Object orNull() {
        return this.reference;
    }

    @Override // defpackage.dn3
    public String toString() {
        return "Optional.of(" + this.reference + ")";
    }

    @Override // defpackage.dn3
    public <V> dn3 transform(uv1 uv1Var) {
        return new sw3(fw3.o(uv1Var.apply(this.reference), "the Function passed to Optional.transform() must not return null."));
    }

    @Override // defpackage.dn3
    public dn3 or(dn3 dn3Var) {
        fw3.n(dn3Var);
        return this;
    }

    @Override // defpackage.dn3
    public Object or(mr4 mr4Var) {
        fw3.n(mr4Var);
        return this.reference;
    }
}
