package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum qt {
    OPEN(false),
    CLOSED(true);

    final boolean inclusive;

    qt(boolean z) {
        this.inclusive = z;
    }

    public static qt forBoolean(boolean z) {
        return z ? CLOSED : OPEN;
    }
}
