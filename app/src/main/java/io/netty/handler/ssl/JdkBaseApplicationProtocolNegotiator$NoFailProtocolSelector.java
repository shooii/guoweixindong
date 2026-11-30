package io.netty.handler.ssl;

import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector implements JdkApplicationProtocolNegotiator$ProtocolSelector {
    private final JdkSslEngine engineWrapper;
    private final Set<String> supportedProtocols;

    public JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector(JdkSslEngine jdkSslEngine, Set<String> set) {
        this.engineWrapper = jdkSslEngine;
        this.supportedProtocols = set;
    }

    public String noSelectMatchFound() throws Exception {
        this.engineWrapper.setNegotiatedApplicationProtocol(null);
        return null;
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector
    public String select(List<String> list) throws Exception {
        for (String str : this.supportedProtocols) {
            if (list.contains(str)) {
                this.engineWrapper.setNegotiatedApplicationProtocol(str);
                return str;
            }
        }
        return noSelectMatchFound();
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelector
    public void unsupported() {
        this.engineWrapper.setNegotiatedApplicationProtocol(null);
    }
}
