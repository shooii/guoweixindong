package io.netty.handler.ssl;

import io.netty.buffer.ByteBufUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import javax.crypto.SecretKey;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SslMasterKeyHandler$WiresharkSslMasterKeyHandler extends SslMasterKeyHandler {
    private static final InternalLogger wireshark_logger = InternalLoggerFactory.getInstance("io.netty.wireshark");

    private SslMasterKeyHandler$WiresharkSslMasterKeyHandler() {
    }

    @Override // io.netty.handler.ssl.SslMasterKeyHandler
    public void accept(SecretKey secretKey, SSLSession sSLSession) {
        if (secretKey.getEncoded().length != 48) {
            xm5.a("An invalid length master key was provided.");
        } else {
            wireshark_logger.warn("RSA Session-ID:{} Master-Key:{}", ByteBufUtil.hexDump(sSLSession.getId()).toLowerCase(), ByteBufUtil.hexDump(secretKey.getEncoded()).toLowerCase());
        }
    }

    public /* synthetic */ SslMasterKeyHandler$WiresharkSslMasterKeyHandler(SslMasterKeyHandler$1 sslMasterKeyHandler$1) {
        this();
    }
}
