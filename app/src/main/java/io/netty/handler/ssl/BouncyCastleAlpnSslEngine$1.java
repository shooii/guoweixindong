package io.netty.handler.ssl;

import java.util.function.BiConsumer;
import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BouncyCastleAlpnSslEngine$1 implements BiConsumer<SSLEngine, JdkAlpnSslEngine$AlpnSelector> {
    @Override // java.util.function.BiConsumer
    public /* bridge */ /* synthetic */ void accept(SSLEngine sSLEngine, JdkAlpnSslEngine$AlpnSelector jdkAlpnSslEngine$AlpnSelector) {
        accept2(sSLEngine, jdkAlpnSslEngine$AlpnSelector);
    }

    /* JADX INFO: renamed from: accept, reason: avoid collision after fix types in other method */
    public void accept2(SSLEngine sSLEngine, JdkAlpnSslEngine$AlpnSelector jdkAlpnSslEngine$AlpnSelector) {
        BouncyCastleAlpnSslUtils.setHandshakeApplicationProtocolSelector(sSLEngine, jdkAlpnSslEngine$AlpnSelector);
    }
}
