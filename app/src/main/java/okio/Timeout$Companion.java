package okio;

import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Timeout$Companion {
    public /* synthetic */ Timeout$Companion(ts0 ts0Var) {
        this();
    }

    public final long minTimeout(long j, long j2) {
        return (j != 0 && (j2 == 0 || j < j2)) ? j : j2;
    }

    private Timeout$Companion() {
    }
}
