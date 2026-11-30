package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class rh5 extends th0 {
    public static final Void l = null;
    public final cv2 k;

    public rh5(cv2 cv2Var) {
        this.k = cv2Var;
    }

    @Override // defpackage.th0
    public /* bridge */ /* synthetic */ cv2$b C(Object obj, cv2$b cv2_b) {
        return I((Void) obj, cv2_b);
    }

    @Override // defpackage.th0
    public /* bridge */ /* synthetic */ long D(Object obj, long j, cv2$b cv2_b) {
        return K((Void) obj, j, cv2_b);
    }

    @Override // defpackage.th0
    public /* bridge */ /* synthetic */ int E(Object obj, int i) {
        return M((Void) obj, i);
    }

    @Override // defpackage.th0
    public /* bridge */ /* synthetic */ void F(Object obj, cv2 cv2Var, iz4 iz4Var) {
        O((Void) obj, cv2Var, iz4Var);
    }

    public abstract cv2$b H(cv2$b cv2_b);

    public final cv2$b I(Void r1, cv2$b cv2_b) {
        return H(cv2_b);
    }

    public final long K(Void r1, long j, cv2$b cv2_b) {
        return J(j, cv2_b);
    }

    public final int M(Void r1, int i) {
        return L(i);
    }

    public abstract void N(iz4 iz4Var);

    public final void O(Void r1, cv2 cv2Var, iz4 iz4Var) {
        N(iz4Var);
    }

    public final void P() {
        G(l, this.k);
    }

    public abstract void Q();

    @Override // defpackage.cv2
    public eu2 d() {
        return this.k.d();
    }

    @Override // defpackage.cv2
    public boolean m() {
        return this.k.m();
    }

    @Override // defpackage.cv2
    public iz4 n() {
        return this.k.n();
    }

    @Override // defpackage.th0, defpackage.bo
    public final void y(s25 s25Var) {
        super.y(s25Var);
        Q();
    }

    public int L(int i) {
        return i;
    }

    public long J(long j, cv2$b cv2_b) {
        return j;
    }
}
