package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eh$c extends Exception {
    public final int audioTrackState;
    public final zr1 format;
    public final boolean isRecoverable;

    public eh$c(int i, int i2, int i3, int i4, int i5, zr1 zr1Var, boolean z, Exception exc) {
        StringBuilder sb = new StringBuilder("AudioTrack init failed ");
        sb.append(i);
        sb.append(" Config(");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(i4);
        sb.append(", ");
        sb.append(i5);
        sb.append(") ");
        sb.append(zr1Var);
        sb.append(z ? " (recoverable)" : "");
        this(sb.toString(), i, zr1Var, z, exc);
    }

    public eh$c(String str, int i, zr1 zr1Var, boolean z, Throwable th) {
        super(str, th);
        this.audioTrackState = i;
        this.isRecoverable = z;
        this.format = zr1Var;
    }
}
