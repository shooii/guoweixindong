package io.netty.handler.ssl;

import java.util.Set;
import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JdkBaseApplicationProtocolNegotiator$2 implements JdkApplicationProtocolNegotiator$ProtocolSelectorFactory {
    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator$ProtocolSelectorFactory
    public JdkApplicationProtocolNegotiator$ProtocolSelector newSelector(SSLEngine sSLEngine, Set<String> set) {
        return new JdkBaseApplicationProtocolNegotiator$NoFailProtocolSelector((JdkSslEngine) sSLEngine, set);
    }
}
