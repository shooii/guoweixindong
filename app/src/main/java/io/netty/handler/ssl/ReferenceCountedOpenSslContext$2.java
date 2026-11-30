package io.netty.handler.ssl;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ReferenceCountedOpenSslContext$2 implements OpenSslApplicationProtocolNegotiator {
    @Override // io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator
    public ApplicationProtocolConfig$Protocol protocol() {
        return ApplicationProtocolConfig$Protocol.NONE;
    }

    @Override // io.netty.handler.ssl.ApplicationProtocolNegotiator
    public List<String> protocols() {
        return Collections.EMPTY_LIST;
    }

    @Override // io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator
    public ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedListenerFailureBehavior() {
        return ApplicationProtocolConfig$SelectedListenerFailureBehavior.ACCEPT;
    }

    @Override // io.netty.handler.ssl.OpenSslApplicationProtocolNegotiator
    public ApplicationProtocolConfig$SelectorFailureBehavior selectorFailureBehavior() {
        return ApplicationProtocolConfig$SelectorFailureBehavior.CHOOSE_MY_LAST_PROTOCOL;
    }
}
