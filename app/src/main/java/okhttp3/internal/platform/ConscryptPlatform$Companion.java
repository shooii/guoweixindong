package okhttp3.internal.platform;

import defpackage.ts0;
import org.conscrypt.Conscrypt;
import org.conscrypt.Conscrypt$Version;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ConscryptPlatform$Companion {
    public /* synthetic */ ConscryptPlatform$Companion(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ boolean atLeastVersion$default(ConscryptPlatform$Companion conscryptPlatform$Companion, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return conscryptPlatform$Companion.atLeastVersion(i, i2, i3);
    }

    public final boolean atLeastVersion(int i, int i2, int i3) {
        Conscrypt$Version conscrypt$VersionVersion = Conscrypt.version();
        if (conscrypt$VersionVersion.major() != i) {
            return conscrypt$VersionVersion.major() > i;
        }
        if (conscrypt$VersionVersion.minor() != i2) {
            return conscrypt$VersionVersion.minor() > i2;
        }
        return conscrypt$VersionVersion.patch() >= i3;
    }

    public final ConscryptPlatform buildIfSupported() {
        if (isSupported()) {
            return new ConscryptPlatform(null);
        }
        return null;
    }

    public final boolean isSupported() {
        return ConscryptPlatform.access$isSupported$cp();
    }

    private ConscryptPlatform$Companion() {
    }
}
