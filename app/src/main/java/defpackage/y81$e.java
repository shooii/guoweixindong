package defpackage;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y81$e implements Serializable {
    private static final long serialVersionUID = 0;
    private final y81 equivalence;
    private final Object reference;

    private y81$e(y81 y81Var, Object obj) {
        this.equivalence = (y81) fw3.n(y81Var);
        this.reference = obj;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y81$e)) {
            return false;
        }
        y81$e y81_e = (y81$e) obj;
        if (this.equivalence.equals(y81_e.equivalence)) {
            return this.equivalence.equivalent(this.reference, y81_e.reference);
        }
        return false;
    }

    public Object get() {
        return this.reference;
    }

    public int hashCode() {
        return this.equivalence.hash(this.reference);
    }

    public String toString() {
        return this.equivalence + ".wrap(" + this.reference + ")";
    }

    public /* synthetic */ y81$e(y81 y81Var, Object obj, y81$a y81_a) {
        this(y81Var, obj);
    }
}
