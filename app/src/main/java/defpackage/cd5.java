package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cd5 extends fs1 {
    public final String b;
    public int c;

    public cd5(w40 w40Var) {
        super(w40Var);
        this.b = "virtual-" + w40Var.g() + "-" + UUID.randomUUID().toString();
    }

    public void a(int i) {
        this.c = i;
    }

    @Override // defpackage.fs1, defpackage.v40
    public int f() {
        return u(0);
    }

    @Override // defpackage.fs1, defpackage.w40
    public String g() {
        return this.b;
    }

    @Override // defpackage.fs1, defpackage.v40
    public int u(int i) {
        return t25.u(super.u(i) - this.c);
    }
}
