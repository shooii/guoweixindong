package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kg$b extends Exception {
    public final int errorCode;
    public final boolean isRecoverable;

    public kg$b(int i, boolean z) {
        super("AudioOutput write failed: " + i);
        this.isRecoverable = z;
        this.errorCode = i;
    }
}
