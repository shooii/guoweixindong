package okhttp3.internal.http2;

import defpackage.ts0;
import java.io.IOException;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Reader$Companion {
    public /* synthetic */ Http2Reader$Companion(ts0 ts0Var) {
        this();
    }

    public final Logger getLogger() {
        return Http2Reader.access$getLogger$cp();
    }

    public final int lengthWithoutPadding(int i, int i2, int i3) throws IOException {
        if ((i2 & 8) != 0) {
            i--;
        }
        if (i3 <= i) {
            return i - i3;
        }
        throw new IOException("PROTOCOL_ERROR padding " + i3 + " > remaining length " + i);
    }

    private Http2Reader$Companion() {
    }
}
