package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class JdkAlpnApplicationProtocolNegotiator$FailureWrapper extends JdkApplicationProtocolNegotiator$AllocatorAwareSslEngineWrapperFactory {
    private JdkAlpnApplicationProtocolNegotiator$FailureWrapper() {
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator$AllocatorAwareSslEngineWrapperFactory
    public SSLEngine wrapSslEngine(SSLEngine sSLEngine, ByteBufAllocator byteBufAllocator, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator, boolean z) {
        throw new RuntimeException("ALPN unsupported. Is your classpath configured correctly? For Conscrypt, add the appropriate Conscrypt JAR to classpath and set the security provider. For Jetty-ALPN, see https://www.eclipse.org/jetty/documentation/current/alpn-chapter.html#alpn-starting");
    }

    public /* synthetic */ JdkAlpnApplicationProtocolNegotiator$FailureWrapper(JdkAlpnApplicationProtocolNegotiator$1 jdkAlpnApplicationProtocolNegotiator$1) {
        this();
    }
}
