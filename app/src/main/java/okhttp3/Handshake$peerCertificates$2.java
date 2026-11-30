package okhttp3;

import defpackage.ev1;
import defpackage.hf0;
import defpackage.qi2;
import java.security.cert.Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Handshake$peerCertificates$2 extends qi2 implements ev1 {
    final /* synthetic */ ev1 $peerCertificatesFn;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Handshake$peerCertificates$2(ev1 ev1Var) {
        super(0);
        this.$peerCertificatesFn = ev1Var;
    }

    @Override // defpackage.ev1
    public final List<Certificate> invoke() {
        try {
            return (List) this.$peerCertificatesFn.invoke();
        } catch (SSLPeerUnverifiedException unused) {
            return hf0.k();
        }
    }

    @Override // defpackage.ev1
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }
}
