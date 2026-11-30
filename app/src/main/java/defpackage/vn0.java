package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vn0 implements h03 {
    public final vn0$a a;

    public vn0(vn0$a vn0_a) {
        this.a = vn0_a;
    }

    @Override // defpackage.h03
    public boolean a(Object obj) {
        return obj.toString().startsWith("data:image");
    }

    @Override // defpackage.h03
    public h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return new h03$a(new j63(obj), new vn0$b(obj.toString(), this.a));
    }
}
