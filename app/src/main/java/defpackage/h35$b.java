package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h35$b extends d35 {
    public h35 a;

    public h35$b(h35 h35Var) {
        this.a = h35Var;
    }

    @Override // defpackage.d35, defpackage.a35$f
    public void a(a35 a35Var) {
        h35 h35Var = this.a;
        if (h35Var.L) {
            return;
        }
        h35Var.b0();
        this.a.L = true;
    }

    @Override // defpackage.a35$f
    public void b(a35 a35Var) {
        h35 h35Var = this.a;
        int i = h35Var.K - 1;
        h35Var.K = i;
        if (i == 0) {
            h35Var.L = false;
            h35Var.o();
        }
        a35Var.O(this);
    }
}
