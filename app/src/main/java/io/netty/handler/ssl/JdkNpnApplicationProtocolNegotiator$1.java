package io.netty.handler.ssl;

import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JdkNpnApplicationProtocolNegotiator$1 implements JdkApplicationProtocolNegotiator$SslEngineWrapperFactory {
    public JdkNpnApplicationProtocolNegotiator$1() {
        if (JettyNpnSslEngine.isAvailable()) {
            return;
        }
        tl5.a("NPN unsupported. Is your classpath configured correctly? See https://wiki.eclipse.org/Jetty/Feature/NPN");
        throw null;
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator$SslEngineWrapperFactory
    public SSLEngine wrapSslEngine(SSLEngine sSLEngine, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator, boolean z) {
        return new JettyNpnSslEngine(sSLEngine, jdkApplicationProtocolNegotiator, z);
    }
}
