package io.netty.handler.ssl;

import javax.net.ssl.X509KeyManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory {
    private final Iterable<String> aliases;
    private final X509KeyManager keyManager;
    private final String password;

    public OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory(X509KeyManager x509KeyManager, String str, Iterable<String> iterable) {
        this.keyManager = x509KeyManager;
        this.password = str;
        this.aliases = iterable;
    }

    public static /* synthetic */ X509KeyManager access$000(OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory) {
        return openSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory.keyManager;
    }

    public OpenSslKeyMaterialProvider newProvider() {
        return new OpenSslX509KeyManagerFactory$OpenSslKeyManagerFactorySpi$ProviderFactory$OpenSslPopulatedKeyMaterialProvider(this.keyManager, this.password, this.aliases);
    }
}
