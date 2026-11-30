package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class u74 extends t74 implements ew1 {
    private final int arity;

    public u74(int i, rk0 rk0Var) {
        super(rk0Var);
        this.arity = i;
    }

    @Override // defpackage.ew1
    public int getArity() {
        return this.arity;
    }

    @Override // defpackage.mn
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strD = r44.d(this);
        strD.getClass();
        return strD;
    }

    public u74(int i) {
        this(i, null);
    }
}
