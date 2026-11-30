package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t72$a extends Exception {
    private final t72$a$a mFailureType;

    public t72$a(String str) {
        super(str);
        this.mFailureType = t72$a$a.UNKNOWN;
    }

    public t72$a$a getFailureType() {
        return this.mFailureType;
    }

    public t72$a(String str, t72$a$a t72_a_a) {
        super(str);
        this.mFailureType = t72_a_a;
    }
}
