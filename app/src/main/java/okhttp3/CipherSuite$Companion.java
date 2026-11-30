package okhttp3;

import defpackage.ap4;
import defpackage.ts0;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CipherSuite$Companion {
    public /* synthetic */ CipherSuite$Companion(ts0 ts0Var) {
        this();
    }

    public static final /* synthetic */ CipherSuite access$init(CipherSuite$Companion cipherSuite$Companion, String str, int i) {
        return cipherSuite$Companion.init(str, i);
    }

    private final CipherSuite init(String str, int i) {
        CipherSuite cipherSuite = new CipherSuite(str, null);
        CipherSuite.access$getINSTANCES$cp().put(str, cipherSuite);
        return cipherSuite;
    }

    private final String secondaryName(String str) {
        if (ap4.B(str, "TLS_", false, 2, null)) {
            return "SSL_".concat(str.substring(4));
        }
        return ap4.B(str, "SSL_", false, 2, null) ? "TLS_".concat(str.substring(4)) : str;
    }

    public final synchronized CipherSuite forJavaName(String str) {
        CipherSuite cipherSuite;
        try {
            str.getClass();
            cipherSuite = (CipherSuite) CipherSuite.access$getINSTANCES$cp().get(str);
            if (cipherSuite == null) {
                cipherSuite = (CipherSuite) CipherSuite.access$getINSTANCES$cp().get(secondaryName(str));
                if (cipherSuite == null) {
                    cipherSuite = new CipherSuite(str, null);
                }
                CipherSuite.access$getINSTANCES$cp().put(str, cipherSuite);
            }
        } catch (Throwable th) {
            throw th;
        }
        return cipherSuite;
    }

    public final Comparator<String> getORDER_BY_NAME$okhttp() {
        return CipherSuite.access$getORDER_BY_NAME$cp();
    }

    private CipherSuite$Companion() {
    }
}
