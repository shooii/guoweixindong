package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;
import java.util.Collections;
import java.util.LinkedHashSet;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ConscryptAlpnSslEngine$ServerEngine extends ConscryptAlpnSslEngine {
    private final JdkApplicationProtocolNegotiator$ProtocolSelector protocolSelector;

    public ConscryptAlpnSslEngine$ServerEngine(SSLEngine sSLEngine, ByteBufAllocator byteBufAllocator, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator) {
        super(sSLEngine, byteBufAllocator, jdkApplicationProtocolNegotiator.protocols(), null);
        org.conscrypt.Conscrypt.setHandshakeListener(sSLEngine, new ConscryptAlpnSslEngine$ServerEngine$1(this));
        this.protocolSelector = (JdkApplicationProtocolNegotiator$ProtocolSelector) ObjectUtil.checkNotNull(jdkApplicationProtocolNegotiator.protocolSelectorFactory().newSelector(this, new LinkedHashSet(jdkApplicationProtocolNegotiator.protocols())), "protocolSelector");
    }

    public static /* synthetic */ void access$200(ConscryptAlpnSslEngine$ServerEngine conscryptAlpnSslEngine$ServerEngine) throws SSLException {
        conscryptAlpnSslEngine$ServerEngine.selectProtocol();
    }

    private void selectProtocol() throws SSLException {
        try {
            String applicationProtocol = org.conscrypt.Conscrypt.getApplicationProtocol(getWrappedEngine());
            this.protocolSelector.select(applicationProtocol != null ? Collections.singletonList(applicationProtocol) : Collections.EMPTY_LIST);
        } catch (Throwable th) {
            throw SslUtils.toSSLHandshakeException(th);
        }
    }
}
