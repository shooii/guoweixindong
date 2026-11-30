package io.netty.handler.ssl;

import io.netty.internal.tcnative.CertificateCallback;
import java.util.HashSet;
import java.util.Set;
import javax.net.ssl.SSLException;
import javax.security.auth.x500.X500Principal;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback implements CertificateCallback {
    private final OpenSslEngineMap engineMap;
    private final OpenSslKeyMaterialManager keyManagerHolder;

    public ReferenceCountedOpenSslClientContext$OpenSslClientCertificateCallback(OpenSslEngineMap openSslEngineMap, OpenSslKeyMaterialManager openSslKeyMaterialManager) {
        this.engineMap = openSslEngineMap;
        this.keyManagerHolder = openSslKeyMaterialManager;
    }

    private static String clientKeyType(byte b) {
        if (b == 1) {
            return "RSA";
        }
        if (b == 3) {
            return "DH_RSA";
        }
        switch (b) {
            case WebSocketProtocol.B0_FLAG_RSV1 /* 64 */:
                return "EC";
            case 65:
                return "EC_RSA";
            case 66:
                return "EC_EC";
            default:
                return null;
        }
    }

    private static Set<String> supportedClientKeyTypes(byte[] bArr) {
        if (bArr == null) {
            return ReferenceCountedOpenSslClientContext.access$000();
        }
        HashSet hashSet = new HashSet(bArr.length);
        for (byte b : bArr) {
            String strClientKeyType = clientKeyType(b);
            if (strClientKeyType != null) {
                hashSet.add(strClientKeyType);
            }
        }
        return hashSet;
    }

    @Override // io.netty.internal.tcnative.CertificateCallback
    public void handle(long j, byte[] bArr, byte[][] bArr2) throws Exception {
        X500Principal[] x500PrincipalArr;
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = this.engineMap.get(j);
        if (referenceCountedOpenSslEngine == null) {
            return;
        }
        try {
            Set<String> setSupportedClientKeyTypes = supportedClientKeyTypes(bArr);
            String[] strArr = (String[]) setSupportedClientKeyTypes.toArray(new String[0]);
            if (bArr2 == null) {
                x500PrincipalArr = null;
            } else {
                X500Principal[] x500PrincipalArr2 = new X500Principal[bArr2.length];
                for (int i = 0; i < bArr2.length; i++) {
                    x500PrincipalArr2[i] = new X500Principal(bArr2[i]);
                }
                x500PrincipalArr = x500PrincipalArr2;
            }
            this.keyManagerHolder.setKeyMaterialClientSide(referenceCountedOpenSslEngine, strArr, x500PrincipalArr);
        } catch (Throwable th) {
            referenceCountedOpenSslEngine.initHandshakeException(th);
            if (!(th instanceof Exception)) {
                throw new SSLException(th);
            }
            throw th;
        }
    }
}
