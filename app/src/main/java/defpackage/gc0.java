package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gc0 extends IOException {
    public static final int REASON_INVALID_PERIOD_COUNT = 0;
    public static final int REASON_NOT_SEEKABLE_TO_START = 1;
    public static final int REASON_START_EXCEEDS_END = 2;
    public final int reason;

    public gc0(int i, long j, long j2) {
        super("Illegal clipping: " + getReasonDescription(i, j, j2));
        this.reason = i;
    }

    private static String getReasonDescription(int i, long j, long j2) {
        if (i == 0) {
            return "invalid period count";
        }
        if (i == 1) {
            return "not seekable to start";
        }
        if (i != 2) {
            return "unknown";
        }
        fw3.s((j == -9223372036854775807L || j2 == -9223372036854775807L) ? false : true);
        return "start exceeds end. Start time: " + j + ", End time: " + j2;
    }

    public gc0(int i) {
        this(i, -9223372036854775807L, -9223372036854775807L);
    }
}
