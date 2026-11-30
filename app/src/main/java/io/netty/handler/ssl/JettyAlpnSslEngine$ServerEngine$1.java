package io.netty.handler.ssl;

import java.util.List;
import javax.net.ssl.SSLException;
import org.eclipse.jetty.alpn.ALPN$ServerProvider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JettyAlpnSslEngine$ServerEngine$1 implements ALPN$ServerProvider {
    final /* synthetic */ JettyAlpnSslEngine$ServerEngine this$0;
    final /* synthetic */ JdkApplicationProtocolNegotiator$ProtocolSelector val$protocolSelector;

    public JettyAlpnSslEngine$ServerEngine$1(JettyAlpnSslEngine$ServerEngine jettyAlpnSslEngine$ServerEngine, JdkApplicationProtocolNegotiator$ProtocolSelector jdkApplicationProtocolNegotiator$ProtocolSelector) {
        this.this$0 = jettyAlpnSslEngine$ServerEngine;
        this.val$protocolSelector = jdkApplicationProtocolNegotiator$ProtocolSelector;
    }

    public String select(List<String> list) throws SSLException {
        try {
            return this.val$protocolSelector.select(list);
        } catch (Throwable th) {
            throw SslUtils.toSSLHandshakeException(th);
        }
    }

    public void unsupported() {
        this.val$protocolSelector.unsupported();
    }
}
