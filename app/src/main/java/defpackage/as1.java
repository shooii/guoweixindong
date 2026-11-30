package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class as1 extends r34 {
    private static final as1 INSTANCE;

    static {
        as1 as1Var = new as1();
        INSTANCE = as1Var;
        as1Var.setStackTrace(r34.NO_TRACE);
    }

    private as1() {
    }

    public static as1 getFormatInstance() {
        return r34.isStackTrace ? new as1() : INSTANCE;
    }

    private as1(Throwable th) {
        super(th);
    }

    public static as1 getFormatInstance(Throwable th) {
        return r34.isStackTrace ? new as1(th) : INSTANCE;
    }
}
