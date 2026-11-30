package io.netty.handler.ssl;

import io.netty.util.internal.PlatformDependent;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslX509TrustManagerWrapper$UnsafeTrustManagerWrapper implements OpenSslX509TrustManagerWrapper$TrustManagerWrapper {
    private final long spiOffset;
    private final long tmOffset;

    public OpenSslX509TrustManagerWrapper$UnsafeTrustManagerWrapper(long j, long j2) {
        this.spiOffset = j;
        this.tmOffset = j2;
    }

    @Override // io.netty.handler.ssl.OpenSslX509TrustManagerWrapper$TrustManagerWrapper
    public X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager) {
        if (!(x509TrustManager instanceof X509ExtendedTrustManager)) {
            try {
                SSLContext sSLContextAccess$000 = OpenSslX509TrustManagerWrapper.access$000();
                sSLContextAccess$000.init(null, new TrustManager[]{x509TrustManager}, null);
                Object object = PlatformDependent.getObject(sSLContextAccess$000, this.spiOffset);
                if (object != null) {
                    Object object2 = PlatformDependent.getObject(object, this.tmOffset);
                    if (object2 instanceof X509ExtendedTrustManager) {
                        return (X509TrustManager) object2;
                    }
                }
            } catch (KeyManagementException e) {
                PlatformDependent.throwException(e);
            } catch (NoSuchAlgorithmException e2) {
                PlatformDependent.throwException(e2);
            } catch (NoSuchProviderException e3) {
                PlatformDependent.throwException(e3);
            }
        }
        return x509TrustManager;
    }
}
