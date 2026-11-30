package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class sk0 extends mn {
    private final dl0 _context;
    private transient rk0 intercepted;

    public sk0(rk0 rk0Var) {
        this(rk0Var, rk0Var != null ? rk0Var.getContext() : null);
    }

    @Override // defpackage.mn, defpackage.rk0
    public dl0 getContext() {
        dl0 dl0Var = this._context;
        dl0Var.getClass();
        return dl0Var;
    }

    public final rk0 intercepted() {
        rk0 rk0Var = this.intercepted;
        if (rk0Var != null) {
            return rk0Var;
        }
        getContext().get(tk0.a0);
        this.intercepted = this;
        return this;
    }

    @Override // defpackage.mn
    public void releaseIntercepted() {
        rk0 rk0Var = this.intercepted;
        if (rk0Var == null || rk0Var == this) {
            this.intercepted = ng0.a;
        } else {
            getContext().get(tk0.a0);
            throw null;
        }
    }

    public sk0(rk0 rk0Var, dl0 dl0Var) {
        super(rk0Var);
        this._context = dl0Var;
    }
}
