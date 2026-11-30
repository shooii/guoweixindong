package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m95 extends Exception {
    public final long presentationTimeUs;

    public m95(String str, long j) {
        super(str + getPresentationTimeUsString(j));
        this.presentationTimeUs = j;
    }

    public static m95 from(Exception exc, long j) {
        return exc instanceof m95 ? (m95) exc : new m95(exc, j);
    }

    private static String getPresentationTimeUsString(long j) {
        if (j == -9223372036854775807L) {
            return " @UNSET";
        }
        return " @" + j;
    }

    public static m95 from(Exception exc) {
        return from(exc, -9223372036854775807L);
    }

    public m95(String str) {
        this(str, -9223372036854775807L);
    }

    public m95(String str, Throwable th) {
        this(str, th, -9223372036854775807L);
    }

    public m95(String str, Throwable th, long j) {
        super(str + getPresentationTimeUsString(j), th);
        this.presentationTimeUs = j;
    }

    public m95(Throwable th) {
        this(th, -9223372036854775807L);
    }

    public m95(Throwable th, long j) {
        super(getPresentationTimeUsString(j), th);
        this.presentationTimeUs = j;
    }
}
