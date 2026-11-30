package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dk4$a implements hn0$a {
    public final /* synthetic */ h03$a a;
    public final /* synthetic */ dk4 b;

    public dk4$a(dk4 dk4Var, h03$a h03_a) {
        this.b = dk4Var;
        this.a = h03_a;
    }

    @Override // defpackage.hn0$a
    public void c(Exception exc) {
        if (this.b.g(this.a)) {
            this.b.i(this.a, exc);
        }
    }

    @Override // defpackage.hn0$a
    public void f(Object obj) {
        if (this.b.g(this.a)) {
            this.b.h(this.a, obj);
        }
    }
}
