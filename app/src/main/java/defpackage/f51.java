package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class f51 extends IllegalStateException {
    private f51(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException of(kw4 kw4Var) {
        String strConcat;
        if (!kw4Var.k()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excH = kw4Var.h();
        if (excH != null) {
            strConcat = "failure";
        } else if (kw4Var.l()) {
            strConcat = "result ".concat(String.valueOf(kw4Var.i()));
        } else {
            strConcat = kw4Var.j() ? "cancellation" : "unknown issue";
        }
        return new f51("Complete with: ".concat(strConcat), excH);
    }
}
