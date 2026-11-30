package defpackage;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nu$d$a implements nu$b {
    public final /* synthetic */ nu$d a;

    public nu$d$a(nu$d nu_d) {
        this.a = nu_d;
    }

    @Override // defpackage.nu$b
    public Class a() {
        return InputStream.class;
    }

    @Override // defpackage.nu$b
    public /* bridge */ /* synthetic */ Object b(byte[] bArr) {
        return c(bArr);
    }

    public InputStream c(byte[] bArr) {
        return new ByteArrayInputStream(bArr);
    }
}
