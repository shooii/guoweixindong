package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class cs extends b53 {
    @Override // defpackage.b53
    public /* bridge */ /* synthetic */ b53 f() {
        return m();
    }

    @Override // defpackage.b53
    public void j(b53 b53Var) {
        if (b53Var instanceof cs) {
            super.j(b53Var);
        } else {
            xm5.a("Parent of block must also be block (can not be inline)");
        }
    }

    public cs m() {
        return (cs) super.f();
    }
}
