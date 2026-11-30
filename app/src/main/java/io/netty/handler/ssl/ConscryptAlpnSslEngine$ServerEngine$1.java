package io.netty.handler.ssl;

import javax.net.ssl.SSLException;
import org.conscrypt.HandshakeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ConscryptAlpnSslEngine$ServerEngine$1 extends HandshakeListener {
    final /* synthetic */ ConscryptAlpnSslEngine$ServerEngine this$0;

    public ConscryptAlpnSslEngine$ServerEngine$1(ConscryptAlpnSslEngine$ServerEngine conscryptAlpnSslEngine$ServerEngine) {
        this.this$0 = conscryptAlpnSslEngine$ServerEngine;
    }

    public void onHandshakeFinished() throws SSLException {
        ConscryptAlpnSslEngine$ServerEngine.access$200(this.this$0);
    }
}
