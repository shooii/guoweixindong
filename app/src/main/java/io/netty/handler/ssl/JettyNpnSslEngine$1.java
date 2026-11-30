package io.netty.handler.ssl;

import io.netty.util.internal.PlatformDependent;
import java.util.List;
import org.eclipse.jetty.npn.NextProtoNego$ServerProvider;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JettyNpnSslEngine$1 implements NextProtoNego$ServerProvider {
    final /* synthetic */ JettyNpnSslEngine this$0;
    final /* synthetic */ JdkApplicationProtocolNegotiator val$applicationNegotiator;
    final /* synthetic */ JdkApplicationProtocolNegotiator$ProtocolSelectionListener val$protocolListener;

    public JettyNpnSslEngine$1(JettyNpnSslEngine jettyNpnSslEngine, JdkApplicationProtocolNegotiator$ProtocolSelectionListener jdkApplicationProtocolNegotiator$ProtocolSelectionListener, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator) {
        this.this$0 = jettyNpnSslEngine;
        this.val$protocolListener = jdkApplicationProtocolNegotiator$ProtocolSelectionListener;
        this.val$applicationNegotiator = jdkApplicationProtocolNegotiator;
    }

    public void protocolSelected(String str) {
        try {
            this.val$protocolListener.selected(str);
        } catch (Throwable th) {
            PlatformDependent.throwException(th);
        }
    }

    public List<String> protocols() {
        return this.val$applicationNegotiator.protocols();
    }

    public void unsupported() {
        this.val$protocolListener.unsupported();
    }
}
