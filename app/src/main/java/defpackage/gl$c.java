package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gl$c {
    public int a;
    public int b;
    public int c;

    public gl$c() {
    }

    public void a(op3 op3Var) {
        this.a = op3Var.D();
        this.b = op3Var.D();
        this.c = 0;
    }

    public void b(op3 op3Var) throws rp3 {
        a(op3Var);
        if (this.a == 1414744396) {
            this.c = op3Var.D();
        } else {
            throw rp3.createForMalformedContainer("LIST expected, found: " + this.a, null);
        }
    }

    public /* synthetic */ gl$c(gl$a gl_a) {
        this();
    }
}
