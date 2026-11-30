package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nu$a$a implements nu$b {
    public final /* synthetic */ nu$a a;

    public nu$a$a(nu$a nu_a) {
        this.a = nu_a;
    }

    @Override // defpackage.nu$b
    public Class a() {
        return ByteBuffer.class;
    }

    @Override // defpackage.nu$b
    public /* bridge */ /* synthetic */ Object b(byte[] bArr) {
        return c(bArr);
    }

    public ByteBuffer c(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }
}
