package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class na0 extends r34 {
    private static final na0 INSTANCE;

    static {
        na0 na0Var = new na0();
        INSTANCE = na0Var;
        na0Var.setStackTrace(r34.NO_TRACE);
    }

    private na0() {
    }

    public static na0 getChecksumInstance() {
        return r34.isStackTrace ? new na0() : INSTANCE;
    }

    private na0(Throwable th) {
        super(th);
    }

    public static na0 getChecksumInstance(Throwable th) {
        return r34.isStackTrace ? new na0(th) : INSTANCE;
    }
}
