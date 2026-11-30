package io.netty.handler.ssl;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class OpenSslX509TrustManagerWrapper {
    private static final InternalLogger LOGGER;
    private static final OpenSslX509TrustManagerWrapper$TrustManagerWrapper WRAPPER;

    static {
        SSLContext sSLContextNewSSLContext;
        InternalLogger internalLoggerFactory = InternalLoggerFactory.getInstance((Class<?>) OpenSslX509TrustManagerWrapper.class);
        LOGGER = internalLoggerFactory;
        OpenSslX509TrustManagerWrapper$TrustManagerWrapper openSslX509TrustManagerWrapper$1 = new OpenSslX509TrustManagerWrapper$1();
        Throwable th = null;
        if (PlatformDependent.getUnsafeUnavailabilityCause() == null) {
            try {
                sSLContextNewSSLContext = newSSLContext();
                sSLContextNewSSLContext.init(null, new TrustManager[]{new OpenSslX509TrustManagerWrapper$2()}, null);
            } catch (Throwable th2) {
                th = th2;
                sSLContextNewSSLContext = null;
            }
            if (th != null) {
                LOGGER.debug("Unable to access wrapped TrustManager", th);
            } else {
                Object objDoPrivileged = AccessController.doPrivileged(new OpenSslX509TrustManagerWrapper$3(sSLContextNewSSLContext));
                if (objDoPrivileged instanceof Throwable) {
                    LOGGER.debug("Unable to access wrapped TrustManager", (Throwable) objDoPrivileged);
                } else {
                    openSslX509TrustManagerWrapper$1 = (OpenSslX509TrustManagerWrapper$TrustManagerWrapper) objDoPrivileged;
                }
            }
        } else {
            internalLoggerFactory.debug("Unable to access wrapped TrustManager", (Throwable) null);
        }
        WRAPPER = openSslX509TrustManagerWrapper$1;
    }

    private OpenSslX509TrustManagerWrapper() {
    }

    public static /* synthetic */ SSLContext access$000() throws NoSuchAlgorithmException, NoSuchProviderException {
        return newSSLContext();
    }

    private static SSLContext newSSLContext() throws NoSuchAlgorithmException, NoSuchProviderException {
        return SSLContext.getInstance("TLS", "SunJSSE");
    }

    public static X509TrustManager wrapIfNeeded(X509TrustManager x509TrustManager) {
        return WRAPPER.wrapIfNeeded(x509TrustManager);
    }
}
