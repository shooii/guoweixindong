package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.util.Collections;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.KeyManagerFactorySpi;
import javax.net.ssl.ManagerFactoryParameters;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi extends KeyManagerFactorySpi {
    final KeyManagerFactory kmf;
    private volatile OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory providerFactory;

    public OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi(KeyManagerFactory keyManagerFactory) {
        this.kmf = (KeyManagerFactory) ObjectUtil.checkNotNull(keyManagerFactory, "kmf");
    }

    private static String password(char[] cArr) {
        if (cArr == null || cArr.length == 0) {
            return null;
        }
        return new String(cArr);
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
    public KeyManager[] engineGetKeyManagers() {
        OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory = this.providerFactory;
        if (openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory != null) {
            return new KeyManager[]{OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory.access$000(openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory)};
        }
        uk5.a("engineInit(...) not called yet");
        return null;
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
    public synchronized void engineInit(KeyStore keyStore, char[] cArr) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyStoreException {
        if (this.providerFactory != null) {
            throw new KeyStoreException("Already initialized");
        }
        if (!keyStore.aliases().hasMoreElements()) {
            throw new KeyStoreException("No aliases found");
        }
        this.kmf.init(keyStore, cArr);
        this.providerFactory = new OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory(ReferenceCountedOpenSslContext.chooseX509KeyManager(this.kmf.getKeyManagers()), password(cArr), Collections.list(keyStore.aliases()));
    }

    public OpenSslKeyMaterialProvider newProvider() {
        OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory = this.providerFactory;
        if (openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory != null) {
            return openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory.newProvider();
        }
        uk5.a("engineInit(...) not called yet");
        return null;
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
    public void engineInit(ManagerFactoryParameters managerFactoryParameters) throws InvalidAlgorithmParameterException {
        throw new InvalidAlgorithmParameterException("Not supported");
    }
}
