package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.X509KeyManager;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class OpenSslCachingX509KeyManagerFactory extends KeyManagerFactory {
    private final int maxCachedEntries;

    public OpenSslCachingX509KeyManagerFactory(KeyManagerFactory keyManagerFactory, int i) {
        super(new OpenSslCachingX509KeyManagerFactory$1(keyManagerFactory), keyManagerFactory.getProvider(), keyManagerFactory.getAlgorithm());
        this.maxCachedEntries = ObjectUtil.checkPositive(i, "maxCachedEntries");
    }

    public OpenSslKeyMaterialProvider newProvider(String str) {
        X509KeyManager x509KeyManagerChooseX509KeyManager = ReferenceCountedOpenSslContext.chooseX509KeyManager(getKeyManagers());
        return "sun.security.ssl.X509KeyManagerImpl".equals(x509KeyManagerChooseX509KeyManager.getClass().getName()) ? new OpenSslKeyMaterialProvider(x509KeyManagerChooseX509KeyManager, str) : new OpenSslCachingKeyMaterialProvider(ReferenceCountedOpenSslContext.chooseX509KeyManager(getKeyManagers()), str, this.maxCachedEntries);
    }

    public OpenSslCachingX509KeyManagerFactory(KeyManagerFactory keyManagerFactory) {
        this(keyManagerFactory, Segment.SHARE_MINIMUM);
    }
}
