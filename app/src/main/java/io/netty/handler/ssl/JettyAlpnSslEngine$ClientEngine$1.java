package io.netty.handler.ssl;

import java.util.List;
import javax.net.ssl.SSLException;
import org.eclipse.jetty.alpn.ALPN$ClientProvider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JettyAlpnSslEngine$ClientEngine$1 implements ALPN$ClientProvider {
    final /* synthetic */ JettyAlpnSslEngine$ClientEngine this$0;
    final /* synthetic */ JdkApplicationProtocolNegotiator val$applicationNegotiator;
    final /* synthetic */ JdkApplicationProtocolNegotiator$ProtocolSelectionListener val$protocolListener;

    public JettyAlpnSslEngine$ClientEngine$1(JettyAlpnSslEngine$ClientEngine jettyAlpnSslEngine$ClientEngine, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator, JdkApplicationProtocolNegotiator$ProtocolSelectionListener jdkApplicationProtocolNegotiator$ProtocolSelectionListener) {
        this.this$0 = jettyAlpnSslEngine$ClientEngine;
        this.val$applicationNegotiator = jdkApplicationProtocolNegotiator;
        this.val$protocolListener = jdkApplicationProtocolNegotiator$ProtocolSelectionListener;
    }

    public List<String> protocols() {
        return this.val$applicationNegotiator.protocols();
    }

    public void selected(String str) throws SSLException {
        try {
            this.val$protocolListener.selected(str);
        } catch (Throwable th) {
            throw SslUtils.toSSLHandshakeException(th);
        }
    }

    public void unsupported() {
        this.val$protocolListener.unsupported();
    }
}
