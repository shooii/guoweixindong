package io.netty.handler.ssl;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener implements JdkApplicationProtocolNegotiator$ProtocolSelectionListener {
    private final JdkSslEngine engineWrapper;
    private final List<String> supportedProtocols;

    public JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener(JdkSslEngine jdkSslEngine, List<String> list) {
        this.engineWrapper = jdkSslEngine;
        this.supportedProtocols = list;
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener
    public void selected(String str) throws Exception {
        if (this.supportedProtocols.contains(str)) {
            this.engineWrapper.setNegotiatedApplicationProtocol(str);
        } else {
            noSelectedMatchFound(str);
        }
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectionListener
    public void unsupported() {
        this.engineWrapper.setNegotiatedApplicationProtocol(null);
    }

    public void noSelectedMatchFound(String str) throws Exception {
    }
}
