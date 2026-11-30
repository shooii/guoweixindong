package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class t74 extends mn {
    public t74(rk0 rk0Var) {
        super(rk0Var);
        if (rk0Var == null || rk0Var.getContext() == q71.INSTANCE) {
            return;
        }
        xm5.a("Coroutines with restricted suspension must have EmptyCoroutineContext");
        throw null;
    }

    @Override // defpackage.mn, defpackage.rk0
    public dl0 getContext() {
        return q71.INSTANCE;
    }
}
