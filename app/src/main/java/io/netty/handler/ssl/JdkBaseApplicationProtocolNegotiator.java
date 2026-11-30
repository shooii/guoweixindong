package io.netty.handler.ssl;

import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
class JdkBaseApplicationProtocolNegotiator implements JdkApplicationProtocolNegotiator {
    private final JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory listenerFactory;
    private final List<String> protocols;
    private final JdkApplicationProtocolNegotiator$ProtocolSelectorFactory selectorFactory;
    private final JdkApplicationProtocolNegotiator$SslEngineWrapperFactory wrapperFactory;
    static final JdkApplicationProtocolNegotiator$ProtocolSelectorFactory FAIL_SELECTOR_FACTORY = new JdkBaseApplicationProtocolNegotiator$1();
    static final JdkApplicationProtocolNegotiator$ProtocolSelectorFactory NO_FAIL_SELECTOR_FACTORY = new JdkBaseApplicationProtocolNegotiator$2();
    static final JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory FAIL_SELECTION_LISTENER_FACTORY = new JdkBaseApplicationProtocolNegotiator$3();
    static final JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory NO_FAIL_SELECTION_LISTENER_FACTORY = new JdkBaseApplicationProtocolNegotiator$4();

    private JdkBaseApplicationProtocolNegotiator(JdkApplicationProtocolNegotiator$SslEngineWrapperFactory jdkApplicationProtocolNegotiator$SslEngineWrapperFactory, JdkApplicationProtocolNegotiator$ProtocolSelectorFactory jdkApplicationProtocolNegotiator$ProtocolSelectorFactory, JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory jdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory, List<String> list) {
        this.wrapperFactory = (JdkApplicationProtocolNegotiator$SslEngineWrapperFactory) ObjectUtil.checkNotNull(jdkApplicationProtocolNegotiator$SslEngineWrapperFactory, "wrapperFactory");
        this.selectorFactory = (JdkApplicationProtocolNegotiator$ProtocolSelectorFactory) ObjectUtil.checkNotNull(jdkApplicationProtocolNegotiator$ProtocolSelectorFactory, "selectorFactory");
        this.listenerFactory = (JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory) ObjectUtil.checkNotNull(jdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory, "listenerFactory");
        this.protocols = Collections.unmodifiableList((List) ObjectUtil.checkNotNull(list, "protocols"));
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator
    public JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory protocolListenerFactory() {
        return this.listenerFactory;
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator
    public JdkApplicationProtocolNegotiator$ProtocolSelectorFactory protocolSelectorFactory() {
        return this.selectorFactory;
    }

    @Override // io.netty.handler.ssl.ApplicationProtocolNegotiator
    public List<String> protocols() {
        return this.protocols;
    }

    @Override // io.netty.handler.ssl.JdkApplicationProtocolNegotiator
    public JdkApplicationProtocolNegotiator$SslEngineWrapperFactory wrapperFactory() {
        return this.wrapperFactory;
    }

    public JdkBaseApplicationProtocolNegotiator(JdkApplicationProtocolNegotiator$SslEngineWrapperFactory jdkApplicationProtocolNegotiator$SslEngineWrapperFactory, JdkApplicationProtocolNegotiator$ProtocolSelectorFactory jdkApplicationProtocolNegotiator$ProtocolSelectorFactory, JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory jdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory, String... strArr) {
        this(jdkApplicationProtocolNegotiator$SslEngineWrapperFactory, jdkApplicationProtocolNegotiator$ProtocolSelectorFactory, jdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory, ApplicationProtocolUtil.toList(strArr));
    }

    public JdkBaseApplicationProtocolNegotiator(JdkApplicationProtocolNegotiator$SslEngineWrapperFactory jdkApplicationProtocolNegotiator$SslEngineWrapperFactory, JdkApplicationProtocolNegotiator$ProtocolSelectorFactory jdkApplicationProtocolNegotiator$ProtocolSelectorFactory, JdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory jdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory, Iterable<String> iterable) {
        this(jdkApplicationProtocolNegotiator$SslEngineWrapperFactory, jdkApplicationProtocolNegotiator$ProtocolSelectorFactory, jdkApplicationProtocolNegotiator$ProtocolSelectionListenerFactory, ApplicationProtocolUtil.toList(iterable));
    }
}
