package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class sp4 {
    public final Object a;
    public final qp4 b;
    public volatile boolean c = true;

    public sp4(Object obj, qp4 qp4Var) {
        this.a = obj;
        this.b = qp4Var;
    }

    public boolean equals(Object obj) {
        if (obj instanceof sp4) {
            sp4 sp4Var = (sp4) obj;
            if (this.a == sp4Var.a && this.b.equals(sp4Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.f.hashCode();
    }
}
