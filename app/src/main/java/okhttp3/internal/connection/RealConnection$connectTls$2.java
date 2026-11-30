package okhttp3.internal.connection;

import defpackage.ev1;
import defpackage.if0;
import defpackage.qi2;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Handshake;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealConnection$connectTls$2 extends qi2 implements ev1 {
    final /* synthetic */ RealConnection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealConnection$connectTls$2(RealConnection realConnection) {
        super(0);
        this.this$0 = realConnection;
    }

    @Override // defpackage.ev1
    public final List<X509Certificate> invoke() {
        Handshake handshakeAccess$getHandshake$p = RealConnection.access$getHandshake$p(this.this$0);
        handshakeAccess$getHandshake$p.getClass();
        List<Certificate> listPeerCertificates = handshakeAccess$getHandshake$p.peerCertificates();
        ArrayList arrayList = new ArrayList(if0.u(listPeerCertificates, 10));
        for (Certificate certificate : listPeerCertificates) {
            certificate.getClass();
            arrayList.add((X509Certificate) certificate);
        }
        return arrayList;
    }

    @Override // defpackage.ev1
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }
}
