package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x54$b implements li0$a {
    public final h64 a;
    public final /* synthetic */ x54 b;

    public x54$b(x54 x54Var, h64 h64Var) {
        this.b = x54Var;
        this.a = h64Var;
    }

    @Override // defpackage.li0$a
    public void a(boolean z) {
        if (z) {
            synchronized (this.b) {
                this.a.e();
            }
        }
    }
}
