package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jz4 extends qs1 {
    public final eu2 f;

    public jz4(iz4 iz4Var, eu2 eu2Var) {
        super(iz4Var);
        this.f = eu2Var;
    }

    public static jz4 s(iz4 iz4Var, eu2 eu2Var) {
        return iz4Var instanceof jz4 ? new jz4(((jz4) iz4Var).e, eu2Var) : new jz4(iz4Var, eu2Var);
    }

    @Override // defpackage.qs1, defpackage.iz4
    public iz4$c o(int i, iz4$c iz4_c, long j) {
        super.o(i, iz4_c, j);
        eu2 eu2Var = this.f;
        iz4_c.c = eu2Var;
        eu2$h eu2_h = eu2Var.b;
        iz4_c.b = eu2_h != null ? eu2_h.h : null;
        return iz4_c;
    }
}
