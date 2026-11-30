package io.netty.handler.ssl;

import javax.net.ssl.SSLException;
import org.conscrypt.HandshakeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ConscryptAlpnSslEngine$ClientEngine$1 extends HandshakeListener {
    final /* synthetic */ ConscryptAlpnSslEngine$ClientEngine this$0;

    public ConscryptAlpnSslEngine$ClientEngine$1(ConscryptAlpnSslEngine$ClientEngine conscryptAlpnSslEngine$ClientEngine) {
        this.this$0 = conscryptAlpnSslEngine$ClientEngine;
    }

    public void onHandshakeFinished() throws SSLException {
        ConscryptAlpnSslEngine$ClientEngine.access$100(this.this$0);
    }
}
