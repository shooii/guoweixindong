package io.netty.handler.ssl;

import java.util.Set;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class JdkBaseApplicationProtocolNegotiator$FailProtocolSelector extends JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector {
    public JdkBaseApplicationProtocolNegotiator$FailProtocolSelector(JdkSslEngine jdkSslEngine, Set<String> set) {
        super(jdkSslEngine, set);
    }

    @Override // io.netty.handler.ssl.JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector
    public String noSelectMatchFound() throws Exception {
        throw new SSLHandshakeException("Selected protocol is not supported");
    }
}
