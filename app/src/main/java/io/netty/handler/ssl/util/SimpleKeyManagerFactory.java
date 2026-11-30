package io.netty.handler.ssl.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.ObjectUtil;
import java.security.KeyStore;
import java.security.Provider;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.ManagerFactoryParameters;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class SimpleKeyManagerFactory extends KeyManagerFactory {
    private static final Provider PROVIDER = new SimpleKeyManagerFactory$1("", 0.0d, "");
    private static final FastThreadLocal<SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi> CURRENT_SPI = new SimpleKeyManagerFactory$2();

    /* JADX WARN: Illegal instructions before constructor call */
    public SimpleKeyManagerFactory(String str) {
        FastThreadLocal<SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi> fastThreadLocal = CURRENT_SPI;
        super(fastThreadLocal.get(), PROVIDER, (String) ObjectUtil.checkNotNull(str, "name"));
        fastThreadLocal.get().init(this);
        fastThreadLocal.remove();
    }

    public abstract KeyManager[] engineGetKeyManagers();

    public abstract void engineInit(KeyStore keyStore, char[] cArr) throws Exception;

    public abstract void engineInit(ManagerFactoryParameters managerFactoryParameters) throws Exception;

    public SimpleKeyManagerFactory() {
        this("");
    }
}
