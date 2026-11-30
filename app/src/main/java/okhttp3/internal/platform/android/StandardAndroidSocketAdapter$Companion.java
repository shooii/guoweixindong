package okhttp3.internal.platform.android;

import defpackage.ts0;
import okhttp3.internal.platform.Platform;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class StandardAndroidSocketAdapter$Companion {
    public /* synthetic */ StandardAndroidSocketAdapter$Companion(ts0 ts0Var) {
        this();
    }

    public static /* synthetic */ SocketAdapter buildIfSupported$default(StandardAndroidSocketAdapter$Companion standardAndroidSocketAdapter$Companion, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "com.android.org.conscrypt";
        }
        return standardAndroidSocketAdapter$Companion.buildIfSupported(str);
    }

    public final SocketAdapter buildIfSupported(String str) {
        str.getClass();
        try {
            return new StandardAndroidSocketAdapter(Class.forName(str + ".OpenSSLSocketImpl"), Class.forName(str + ".OpenSSLSocketFactoryImpl"), Class.forName(str + ".SSLParametersImpl"));
        } catch (Exception e) {
            Platform.Companion.get().log("unable to load android socket classes", 5, e);
            return null;
        }
    }

    private StandardAndroidSocketAdapter$Companion() {
    }
}
