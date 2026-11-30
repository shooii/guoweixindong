package defpackage;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y81$c implements jw3, Serializable {
    private static final long serialVersionUID = 0;
    private final y81 equivalence;

    @CheckForNull
    private final Object target;

    public y81$c(y81 y81Var, @CheckForNull Object obj) {
        this.equivalence = (y81) fw3.n(y81Var);
        this.target = obj;
    }

    @Override // defpackage.jw3
    public boolean apply(@CheckForNull Object obj) {
        return this.equivalence.equivalent(obj, this.target);
    }

    public boolean equals(@CheckForNull Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y81$c) {
            y81$c y81_c = (y81$c) obj;
            if (this.equivalence.equals(y81_c.equivalence) && ci3.a(this.target, y81_c.target)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ci3.b(this.equivalence, this.target);
    }

    public String toString() {
        return this.equivalence + ".equivalentTo(" + this.target + ")";
    }
}
