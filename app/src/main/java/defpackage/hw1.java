package defpackage;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hw1 extends y81 implements Serializable {
    private static final long serialVersionUID = 0;
    private final uv1 function;
    private final y81 resultEquivalence;

    public hw1(uv1 uv1Var, y81 y81Var) {
        this.function = (uv1) fw3.n(uv1Var);
        this.resultEquivalence = (y81) fw3.n(y81Var);
    }

    @Override // defpackage.y81
    public boolean doEquivalent(Object obj, Object obj2) {
        return this.resultEquivalence.equivalent(this.function.apply(obj), this.function.apply(obj2));
    }

    @Override // defpackage.y81
    public int doHash(Object obj) {
        return this.resultEquivalence.hash(this.function.apply(obj));
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof hw1) {
            hw1 hw1Var = (hw1) obj;
            if (this.function.equals(hw1Var.function) && this.resultEquivalence.equals(hw1Var.resultEquivalence)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ci3.b(this.function, this.resultEquivalence);
    }

    public String toString() {
        return this.resultEquivalence + ".onResultOf(" + this.function + ")";
    }
}
