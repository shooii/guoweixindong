package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class te implements Runnable, yv3 {
    public final iq3 a = new iq3();
    public final l91 b;

    public te(l91 l91Var) {
        this.b = l91Var;
    }

    @Override // defpackage.yv3
    public void a(sp4 sp4Var, Object obj) {
        this.a.a(hq3.a(sp4Var, obj));
        this.b.d().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        hq3 hq3VarB = this.a.b();
        if (hq3VarB != null) {
            this.b.g(hq3VarB);
        } else {
            uk5.a("No pending post available");
        }
    }
}
