package io.netty.handler.ssl.util;

import io.netty.util.internal.PlatformDependent;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import javax.net.ssl.ManagerFactoryParameters;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactorySpi;
import javax.net.ssl.X509ExtendedTrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SimpleTrustManagerFactory$SimpleTrustManagerFactorySpi extends TrustManagerFactorySpi {
    private SimpleTrustManagerFactory parent;
    private volatile TrustManager[] trustManagers;

    private static void wrapIfNeeded(TrustManager[] trustManagerArr) {
        for (int i = 0; i < trustManagerArr.length; i++) {
            TrustManager trustManager = trustManagerArr[i];
            if ((trustManager instanceof X509TrustManager) && !(trustManager instanceof X509ExtendedTrustManager)) {
                trustManagerArr[i] = new X509TrustManagerWrapper((X509TrustManager) trustManager);
            }
        }
    }

    @Override // javax.net.ssl.TrustManagerFactorySpi
    public TrustManager[] engineGetTrustManagers() {
        TrustManager[] trustManagerArrEngineGetTrustManagers = this.trustManagers;
        if (trustManagerArrEngineGetTrustManagers == null) {
            trustManagerArrEngineGetTrustManagers = this.parent.engineGetTrustManagers();
            if (PlatformDependent.javaVersion() >= 7) {
                wrapIfNeeded(trustManagerArrEngineGetTrustManagers);
            }
            this.trustManagers = trustManagerArrEngineGetTrustManagers;
        }
        return (TrustManager[]) trustManagerArrEngineGetTrustManagers.clone();
    }

    @Override // javax.net.ssl.TrustManagerFactorySpi
    public void engineInit(KeyStore keyStore) throws KeyStoreException {
        try {
            this.parent.engineInit(keyStore);
        } catch (KeyStoreException e) {
            throw e;
        } catch (Exception e2) {
            throw new KeyStoreException(e2);
        }
    }

    public void init(SimpleTrustManagerFactory simpleTrustManagerFactory) {
        this.parent = simpleTrustManagerFactory;
    }

    @Override // javax.net.ssl.TrustManagerFactorySpi
    public void engineInit(ManagerFactoryParameters managerFactoryParameters) throws InvalidAlgorithmParameterException {
        try {
            this.parent.engineInit(managerFactoryParameters);
        } catch (InvalidAlgorithmParameterException e) {
            throw e;
        } catch (Exception e2) {
            throw new InvalidAlgorithmParameterException(e2);
        }
    }
}
