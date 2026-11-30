package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class uc5 extends RuntimeException {
    private final ws1 fragment;

    public /* synthetic */ uc5(ws1 ws1Var, String str, int i, ts0 ts0Var) {
        this(ws1Var, (i & 2) != 0 ? null : str);
    }

    public final ws1 getFragment() {
        return this.fragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc5(ws1 ws1Var, String str) {
        super(str);
        ws1Var.getClass();
        this.fragment = ws1Var;
    }
}
