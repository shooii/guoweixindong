package okhttp3.internal.platform;

import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class BouncyCastlePlatform$Companion {
    public /* synthetic */ BouncyCastlePlatform$Companion(ts0 ts0Var) {
        this();
    }

    public final BouncyCastlePlatform buildIfSupported() {
        if (isSupported()) {
            return new BouncyCastlePlatform(null);
        }
        return null;
    }

    public final boolean isSupported() {
        return BouncyCastlePlatform.access$isSupported$cp();
    }

    private BouncyCastlePlatform$Companion() {
    }
}
