package io.netty.handler.ssl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
@Deprecated
public interface OpenSslApplicationProtocolNegotiator extends ApplicationProtocolNegotiator {
    ApplicationProtocolConfig$Protocol protocol();

    ApplicationProtocolConfig$SelectedListenerFailureBehavior selectedListenerFailureBehavior();

    ApplicationProtocolConfig$SelectorFailureBehavior selectorFailureBehavior();
}
