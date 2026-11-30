package io.netty.handler.ssl;

import java.util.List;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class JdkBaseApplicationProtocolNegotiator$FailProtocolSelectionListener extends JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener {
    public JdkBaseApplicationProtocolNegotiator$FailProtocolSelectionListener(JdkSslEngine jdkSslEngine, List<String> list) {
        super(jdkSslEngine, list);
    }

    @Override // io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelectionListener
    public void noSelectedMatchFound(String str) throws Exception {
        throw new SSLHandshakeException("No compatible protocols found");
    }
}
