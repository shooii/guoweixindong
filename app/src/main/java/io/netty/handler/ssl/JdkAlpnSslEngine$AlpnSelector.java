package io.netty.handler.ssl;

import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class JdkAlpnSslEngine$AlpnSelector implements BiFunction<SSLEngine, List<String>, String> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean called;
    private final JdkApplicationProtocolNegotiator$ProtocolSelector selector;
    final /* synthetic */ JdkAlpnSslEngine this$0;

    public JdkAlpnSslEngine$AlpnSelector(JdkAlpnSslEngine jdkAlpnSslEngine, JdkApplicationProtocolNegotiator$ProtocolSelector jdkApplicationProtocolNegotiator$ProtocolSelector) {
        this.this$0 = jdkAlpnSslEngine;
        this.selector = jdkApplicationProtocolNegotiator$ProtocolSelector;
    }

    /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
    public String apply2(SSLEngine sSLEngine, List<String> list) {
        this.called = true;
        try {
            String strSelect = this.selector.select(list);
            return strSelect == null ? "" : strSelect;
        } catch (Exception unused) {
            return null;
        }
    }

    public void checkUnsupported() {
        if (!this.called && this.this$0.getApplicationProtocol().isEmpty()) {
            this.selector.unsupported();
        }
    }

    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ String apply(SSLEngine sSLEngine, List<String> list) {
        return apply2(sSLEngine, list);
    }
}
