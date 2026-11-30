package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ui6 extends RuntimeException {
    public ui6(xe6 xe6Var) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final nc6 zza() {
        return new nc6(getMessage());
    }
}
