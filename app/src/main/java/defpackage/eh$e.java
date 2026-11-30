package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eh$e extends Exception {
    public final long actualPresentationTimeUs;
    public final long expectedPresentationTimeUs;

    public eh$e(long j, long j2) {
        super("Unexpected audio track timestamp discontinuity: expected " + j2 + ", got " + j);
        this.actualPresentationTimeUs = j;
        this.expectedPresentationTimeUs = j2;
    }
}
