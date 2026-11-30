package io.netty.handler.ssl.util;

import io.netty.util.internal.PlatformDependent;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactorySpi;
import javax.net.ssl.ManagerFactoryParameters;
import javax.net.ssl.X509ExtendedKeyManager;
import javax.net.ssl.X509KeyManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi extends KeyManagerFactorySpi {
    private volatile KeyManager[] keyManagers;
    private SimpleKeyManagerFactory parent;

    private SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi() {
    }

    private static void wrapIfNeeded(KeyManager[] keyManagerArr) {
        for (int i = 0; i < keyManagerArr.length; i++) {
            KeyManager keyManager = keyManagerArr[i];
            if ((keyManager instanceof X509KeyManager) && !(keyManager instanceof X509ExtendedKeyManager)) {
                keyManagerArr[i] = new X509KeyManagerWrapper((X509KeyManager) keyManager);
            }
        }
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
    public KeyManager[] engineGetKeyManagers() {
        KeyManager[] keyManagerArrEngineGetKeyManagers = this.keyManagers;
        if (keyManagerArrEngineGetKeyManagers == null) {
            keyManagerArrEngineGetKeyManagers = this.parent.engineGetKeyManagers();
            if (PlatformDependent.javaVersion() >= 7) {
                wrapIfNeeded(keyManagerArrEngineGetKeyManagers);
            }
            this.keyManagers = keyManagerArrEngineGetKeyManagers;
        }
        return (KeyManager[]) keyManagerArrEngineGetKeyManagers.clone();
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
    public void engineInit(KeyStore keyStore, char[] cArr) throws KeyStoreException {
        try {
            this.parent.engineInit(keyStore, cArr);
        } catch (KeyStoreException e) {
            throw e;
        } catch (Exception e2) {
            throw new KeyStoreException(e2);
        }
    }

    public void init(SimpleKeyManagerFactory simpleKeyManagerFactory) {
        this.parent = simpleKeyManagerFactory;
    }

    public /* synthetic */ SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi(SimpleKeyManagerFactory$1 simpleKeyManagerFactory$1) {
        this();
    }

    @Override // javax.net.ssl.KeyManagerFactorySpi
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
