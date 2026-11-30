package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class q66 extends r16 {
    public final v66 c;

    public q66(v66 v66Var, int i) {
        super(v66Var.size(), i);
        this.c = v66Var;
    }

    @Override // defpackage.r16
    public final Object a(int i) {
        return this.c.get(i);
    }
}
