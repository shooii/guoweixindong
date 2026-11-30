package io.netty.handler.ssl;

import defpackage.sg2;
import io.netty.buffer.ByteBufAllocator;
import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class JdkAlpnApplicationProtocolNegotiator$AlpnWrapper extends JdkApplicationProtocolNegotiator$AllocatorAwareSslEngineWrapperFactory {
    private JdkAlpnApplicationProtocolNegotiator$AlpnWrapper() {
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator$AllocatorAwareSslEngineWrapperFactory
    public SSLEngine wrapSslEngine(SSLEngine sSLEngine, ByteBufAllocator byteBufAllocator, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator, boolean z) {
        if (Conscrypt.isEngineSupported(sSLEngine)) {
            return z ? ConscryptAlpnSslEngine.newServerEngine(sSLEngine, byteBufAllocator, jdkApplicationProtocolNegotiator) : ConscryptAlpnSslEngine.newClientEngine(sSLEngine, byteBufAllocator, jdkApplicationProtocolNegotiator);
        }
        if (BouncyCastle.isInUse(sSLEngine)) {
            return new BouncyCastleAlpnSslEngine(sSLEngine, jdkApplicationProtocolNegotiator, z);
        }
        if (JdkAlpnSslUtils.supportsAlpn()) {
            return new JdkAlpnSslEngine(sSLEngine, jdkApplicationProtocolNegotiator, z);
        }
        if (JettyAlpnSslEngine.isAvailable()) {
            return z ? JettyAlpnSslEngine.newServerEngine(sSLEngine, jdkApplicationProtocolNegotiator) : JettyAlpnSslEngine.newClientEngine(sSLEngine, jdkApplicationProtocolNegotiator);
        }
        sg2.a("ALPN not supported. Unable to wrap SSLEngine of type '", sSLEngine.getClass().getName(), "')");
        return null;
    }

    public /* synthetic */ JdkAlpnApplicationProtocolNegotiator$AlpnWrapper(JdkAlpnApplicationProtocolNegotiator$1 jdkAlpnApplicationProtocolNegotiator$1) {
        this();
    }
}
