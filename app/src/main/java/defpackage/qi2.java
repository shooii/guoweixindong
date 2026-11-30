package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class qi2 implements ew1, Serializable {
    private final int arity;

    public qi2(int i) {
        this.arity = i;
    }

    @Override // defpackage.ew1
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strE = r44.e(this);
        strE.getClass();
        return strE;
    }
}
