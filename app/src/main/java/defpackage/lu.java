package defpackage;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class lu extends co3 implements Serializable {
    private static final long serialVersionUID = 0;
    final uv1 function;
    final co3 ordering;

    public lu(uv1 uv1Var, co3 co3Var) {
        this.function = (uv1) fw3.n(uv1Var);
        this.ordering = (co3) fw3.n(co3Var);
    }

    @Override // defpackage.co3, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return this.ordering.compare(this.function.apply(obj), this.function.apply(obj2));
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof lu) {
            lu luVar = (lu) obj;
            if (this.function.equals(luVar.function) && this.ordering.equals(luVar.ordering)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ci3.b(this.function, this.ordering);
    }

    public String toString() {
        return this.ordering + ".onResultOf(" + this.function + ")";
    }
}
