package io.netty.handler.ssl;

import io.netty.util.internal.PlatformDependent;
import java.util.List;
import org.eclipse.jetty.npn.NextProtoNego$ClientProvider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JettyNpnSslEngine$2 implements NextProtoNego$ClientProvider {
    final /* synthetic */ JettyNpnSslEngine this$0;
    final /* synthetic */ JdkApplicationProtocolNegotiator$ProtocolSelector val$protocolSelector;

    public JettyNpnSslEngine$2(JettyNpnSslEngine jettyNpnSslEngine, JdkApplicationProtocolNegotiator$ProtocolSelector jdkApplicationProtocolNegotiator$ProtocolSelector) {
        this.this$0 = jettyNpnSslEngine;
        this.val$protocolSelector = jdkApplicationProtocolNegotiator$ProtocolSelector;
    }

    public String selectProtocol(List<String> list) {
        try {
            return this.val$protocolSelector.select(list);
        } catch (Throwable th) {
            PlatformDependent.throwException(th);
            return null;
        }
    }

    public boolean supports() {
        return true;
    }

    public void unsupported() {
        this.val$protocolSelector.unsupported();
    }
}
