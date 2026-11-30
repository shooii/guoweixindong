package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nu implements h03 {
    public final nu$b a;

    public nu(nu$b nu_b) {
        this.a = nu_b;
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return d((byte[]) obj);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((byte[]) obj, i, i2, jn3Var);
    }

    public h03$a c(byte[] bArr, int i, int i2, jn3 jn3Var) {
        return new h03$a(new j63(bArr), new nu$c(bArr, this.a));
    }

    public boolean d(byte[] bArr) {
        return true;
    }
}
