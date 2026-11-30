package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class gm5 {
    public gm5 a;

    public gm5(gm5 gm5Var) {
        this.a = gm5Var;
    }

    public void a(int i) {
        gm5 gm5Var = this.a;
        if (gm5Var != null) {
            gm5Var.a(i);
        }
    }

    public void b(boolean z) {
        gm5 gm5Var = this.a;
        if (gm5Var != null) {
            gm5Var.b(z);
        }
    }

    public abstract boolean c();

    public int d() {
        gm5 gm5Var = this.a;
        return Math.min(Integer.MAX_VALUE, gm5Var != null ? gm5Var.d() : Integer.MAX_VALUE);
    }

    public final boolean e() {
        gm5 gm5Var = this.a;
        if (gm5Var != null ? gm5Var.e() : true) {
            return c();
        }
        return false;
    }

    public gm5() {
    }
}
