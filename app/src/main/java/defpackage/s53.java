package defpackage;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class s53 extends co3 implements Serializable {
    private static final long serialVersionUID = 0;
    final co3 ordering;

    public s53(co3 co3Var) {
        this.ordering = co3Var;
    }

    @Override // defpackage.co3, java.util.Comparator
    public int compare(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return 1;
        }
        if (obj2 == null) {
            return -1;
        }
        return this.ordering.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof s53) {
            return this.ordering.equals(((s53) obj).ordering);
        }
        return false;
    }

    public int hashCode() {
        return this.ordering.hashCode() ^ (-921210296);
    }

    @Override // defpackage.co3
    public <S> co3 nullsFirst() {
        return this.ordering.nullsFirst();
    }

    @Override // defpackage.co3
    public <S> co3 reverse() {
        return this.ordering.reverse().nullsFirst();
    }

    public String toString() {
        return this.ordering + ".nullsLast()";
    }

    @Override // defpackage.co3
    public <S> co3 nullsLast() {
        return this;
    }
}
