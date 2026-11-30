package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eh$f extends Exception {
    public final int errorCode;
    public final zr1 format;
    public final boolean isRecoverable;

    public eh$f(int i, zr1 zr1Var, boolean z) {
        super("AudioTrack write failed: " + i);
        this.isRecoverable = z;
        this.errorCode = i;
        this.format = zr1Var;
    }
}
