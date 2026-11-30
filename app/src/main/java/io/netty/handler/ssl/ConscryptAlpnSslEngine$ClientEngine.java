package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ConscryptAlpnSslEngine$ClientEngine extends ConscryptAlpnSslEngine {
    private final JdkApplicationProtocolNegotiator$ProtocolSelectionListener protocolListener;

    public ConscryptAlpnSslEngine$ClientEngine(SSLEngine sSLEngine, ByteBufAllocator byteBufAllocator, JdkApplicationProtocolNegotiator jdkApplicationProtocolNegotiator) {
        super(sSLEngine, byteBufAllocator, jdkApplicationProtocolNegotiator.protocols(), null);
        org.conscrypt.Conscrypt.setHandshakeListener(sSLEngine, new ConscryptAlpnSslEngine$ClientEngine$1(this));
        this.protocolListener = (JdkApplicationProtocolNegotiator$ProtocolSelectionListener) ObjectUtil.checkNotNull(jdkApplicationProtocolNegotiator.protocolListenerFactory().newListener(this, jdkApplicationProtocolNegotiator.protocols()), "protocolListener");
    }

    public static /* synthetic */ void access$100(ConscryptAlpnSslEngine$ClientEngine conscryptAlpnSslEngine$ClientEngine) throws SSLException {
        conscryptAlpnSslEngine$ClientEngine.selectProtocol();
    }

    private void selectProtocol() throws SSLException {
        try {
            this.protocolListener.selected(org.conscrypt.Conscrypt.getApplicationProtocol(getWrappedEngine()));
        } catch (Throwable th) {
            throw SslUtils.toSSLHandshakeException(th);
        }
    }
}
