package okhttp3.internal.platform.android;

import defpackage.ts0;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Android10SocketAdapter$Companion {
    public /* synthetic */ Android10SocketAdapter$Companion(ts0 ts0Var) {
        this();
    }

    public final SocketAdapter buildIfSupported() {
        if (isSupported()) {
            return new Android10SocketAdapter();
        }
        return null;
    }

    public final boolean isSupported() {
        return Platform.Companion.isAndroid();
    }

    private Android10SocketAdapter$Companion() {
    }
}
