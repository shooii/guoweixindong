package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;
import org.eclipse.jetty.alpn.ALPN;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class JettyAlpnSslEngine$ClientEngine extends JettyAlpnSslEngine {
    public JettyAlpnSslEngine$ClientEngine(SSLEngine sSLEngine, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator) {
        super(sSLEngine, null);
        ObjectUtil.checkNotNull(jdkApplicationProtocolNegotiator, "applicationNegotiator");
        ALPN.put(sSLEngine, new JettyAlpnSslEngine$ClientEngine$1(this, jdkApplicationProtocolNegotiator, (JdkApplicationProtocolNegotiator$ProtocolSelectionListener) ObjectUtil.checkNotNull(jdkApplicationProtocolNegotiator.protocolListenerFactory().newListener(this, jdkApplicationProtocolNegotiator.protocols()), "protocolListener")));
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, javax.net.ssl.SSLEngine
    public void closeInbound() throws SSLException {
        try {
            ALPN.remove(getWrappedEngine());
        } finally {
            super.closeInbound();
        }
    }

    @Override // io.netty.handler.ssl.JdkSslEngine, javax.net.ssl.SSLEngine
    public void closeOutbound() {
        try {
            ALPN.remove(getWrappedEngine());
        } finally {
            super.closeOutbound();
        }
    }
}
