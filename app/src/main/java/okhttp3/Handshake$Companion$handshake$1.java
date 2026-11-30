package okhttp3;

import defpackage.ev1;
import defpackage.qi2;
import java.security.cert.Certificate;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Handshake$Companion$handshake$1 extends qi2 implements ev1 {
    final /* synthetic */ List<Certificate> $peerCertificatesCopy;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public Handshake$Companion$handshake$1(List<? extends Certificate> list) {
        super(0);
        this.$peerCertificatesCopy = list;
    }

    @Override // defpackage.ev1
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // defpackage.ev1
    public final List<Certificate> invoke() {
        return this.$peerCertificatesCopy;
    }
}
