package okhttp3.internal.platform;

import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AndroidPlatform$Companion {
    public /* synthetic */ AndroidPlatform$Companion(ts0 ts0Var) {
        this();
    }

    public final Platform buildIfSupported() {
        if (isSupported()) {
            return new AndroidPlatform();
        }
        return null;
    }

    public final boolean isSupported() {
        return AndroidPlatform.access$isSupported$cp();
    }

    private AndroidPlatform$Companion() {
    }
}
