package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class q71 implements dl0, Serializable {
    public static final q71 INSTANCE = new q71();
    private static final long serialVersionUID = 0;

    private q71() {
    }

    private final Object readResolve() {
        return INSTANCE;
    }

    public <R> R fold(R r, tv1 tv1Var) {
        tv1Var.getClass();
        return r;
    }

    @Override // defpackage.dl0
    public <E extends dl0$a> E get(dl0$b dl0_b) {
        dl0_b.getClass();
        return null;
    }

    public int hashCode() {
        return 0;
    }

    public dl0 minusKey(dl0$b dl0_b) {
        dl0_b.getClass();
        return this;
    }

    public dl0 plus(dl0 dl0Var) {
        dl0Var.getClass();
        return dl0Var;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
