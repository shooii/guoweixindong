package io.netty.handler.ssl;

import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class JdkSslContext$Defaults {
    List<String> defaultCiphers;
    List<String> defaultCiphersNonTLSv13;
    String[] defaultProtocols;
    Provider defaultProvider;
    Set<String> supportedCiphers;
    Set<String> supportedCiphersNonTLSv13;

    private JdkSslContext$Defaults() {
    }

    public void init() {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, null, null);
            this.defaultProvider = sSLContext.getProvider();
            SSLEngine sSLEngineCreateSSLEngine = sSLContext.createSSLEngine();
            this.defaultProtocols = JdkSslContext.access$100(sSLContext, sSLEngineCreateSSLEngine);
            Set<String> setUnmodifiableSet = Collections.unmodifiableSet(JdkSslContext.access$200(sSLEngineCreateSSLEngine));
            this.supportedCiphers = setUnmodifiableSet;
            this.defaultCiphers = Collections.unmodifiableList(JdkSslContext.access$300(sSLEngineCreateSSLEngine, setUnmodifiableSet));
            ArrayList arrayList = new ArrayList(this.defaultCiphers);
            String[] strArr = SslUtils.DEFAULT_TLSV13_CIPHER_SUITES;
            arrayList.removeAll(Arrays.asList(strArr));
            this.defaultCiphersNonTLSv13 = Collections.unmodifiableList(arrayList);
            LinkedHashSet linkedHashSet = new LinkedHashSet(this.supportedCiphers);
            linkedHashSet.removeAll(Arrays.asList(strArr));
            this.supportedCiphersNonTLSv13 = Collections.unmodifiableSet(linkedHashSet);
        } catch (Exception e) {
            throw new Error("failed to initialize the default SSL context", e);
        }
    }

    public /* synthetic */ JdkSslContext$Defaults(JdkSslContext$1 jdkSslContext$1) {
        this();
    }
}
