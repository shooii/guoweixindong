package androidx.media3.exoplayer;

import android.util.Pair;
import defpackage.cv2$b;
import defpackage.e41;
import defpackage.gu2;
import defpackage.ii2;
import defpackage.jv2;
import defpackage.mv2;
import defpackage.nv2;
import defpackage.om2;
import defpackage.ov2;
import defpackage.pv2;
import defpackage.qv2;
import defpackage.rv2;
import defpackage.sv2;
import defpackage.tv2;
import defpackage.uv2;
import defpackage.vv2;
import defpackage.wv2;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n$a implements jv2, e41 {
    public final n$c a;
    public final /* synthetic */ n b;

    public n$a(n nVar, n$c n_c) {
        this.b = nVar;
        this.a = n_c;
    }

    public static /* synthetic */ void B(n$a n_a, Pair pair, Exception exc) {
        n.e(n_a.b).D(((Integer) pair.first).intValue(), (cv2$b) pair.second, exc);
    }

    public static /* synthetic */ void C(n$a n_a, Pair pair, gu2 gu2Var) {
        n.e(n_a.b).Y(((Integer) pair.first).intValue(), (cv2$b) pair.second, gu2Var);
    }

    public static /* synthetic */ void F(n$a n_a, Pair pair, ii2 ii2Var) {
        n.e(n_a.b).p0(((Integer) pair.first).intValue(), (cv2$b) pair.second, ii2Var);
    }

    public static /* synthetic */ void G(n$a n_a, Pair pair, om2 om2Var, gu2 gu2Var, int i) {
        n.e(n_a.b).V(((Integer) pair.first).intValue(), (cv2$b) pair.second, om2Var, gu2Var, i);
    }

    public static /* synthetic */ void a(n$a n_a, Pair pair, int i) {
        n.e(n_a.b).E(((Integer) pair.first).intValue(), (cv2$b) pair.second, i);
    }

    public static /* synthetic */ void b(n$a n_a, Pair pair) {
        n.e(n_a.b).N(((Integer) pair.first).intValue(), (cv2$b) pair.second);
    }

    public static /* synthetic */ void e(n$a n_a, Pair pair, om2 om2Var, gu2 gu2Var) {
        n.e(n_a.b).b0(((Integer) pair.first).intValue(), (cv2$b) pair.second, om2Var, gu2Var);
    }

    public static /* synthetic */ void l(n$a n_a, Pair pair) {
        n.e(n_a.b).m0(((Integer) pair.first).intValue(), (cv2$b) pair.second);
    }

    public static /* synthetic */ void n(n$a n_a, Pair pair, om2 om2Var, gu2 gu2Var) {
        n.e(n_a.b).c0(((Integer) pair.first).intValue(), (cv2$b) pair.second, om2Var, gu2Var);
    }

    public static /* synthetic */ void s(n$a n_a, Pair pair, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z) {
        n.e(n_a.b).J(((Integer) pair.first).intValue(), (cv2$b) pair.second, om2Var, gu2Var, iOException, z);
    }

    public static /* synthetic */ void x(n$a n_a, Pair pair) {
        n.e(n_a.b).K(((Integer) pair.first).intValue(), (cv2$b) pair.second);
    }

    @Override // defpackage.e41
    public void D(int i, cv2$b cv2_b, Exception exc) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new mv2(this, pairI, exc));
        }
    }

    @Override // defpackage.e41
    public void E(int i, cv2$b cv2_b, int i2) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new qv2(this, pairI, i2));
        }
    }

    public final Pair I(int i, cv2$b cv2_b) {
        cv2$b cv2_b2 = null;
        if (cv2_b != null) {
            cv2$b cv2_bC = n.c(this.a, cv2_b);
            if (cv2_bC == null) {
                return null;
            }
            cv2_b2 = cv2_bC;
        }
        return Pair.create(Integer.valueOf(n.d(this.a, i)), cv2_b2);
    }

    @Override // defpackage.jv2
    public void J(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new wv2(this, pairI, om2Var, gu2Var, iOException, z));
        }
    }

    @Override // defpackage.e41
    public void K(int i, cv2$b cv2_b) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new tv2(this, pairI));
        }
    }

    @Override // defpackage.e41
    public void N(int i, cv2$b cv2_b) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new sv2(this, pairI));
        }
    }

    @Override // defpackage.jv2
    public void V(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var, int i2) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new vv2(this, pairI, om2Var, gu2Var, i2));
        }
    }

    @Override // defpackage.jv2
    public void Y(int i, cv2$b cv2_b, gu2 gu2Var) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new ov2(this, pairI, gu2Var));
        }
    }

    @Override // defpackage.jv2
    public void b0(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new rv2(this, pairI, om2Var, gu2Var));
        }
    }

    @Override // defpackage.jv2
    public void c0(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new uv2(this, pairI, om2Var, gu2Var));
        }
    }

    @Override // defpackage.e41
    public void m0(int i, cv2$b cv2_b) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new pv2(this, pairI));
        }
    }

    @Override // defpackage.e41
    public void p0(int i, cv2$b cv2_b, ii2 ii2Var) {
        Pair pairI = I(i, cv2_b);
        if (pairI != null) {
            n.b(this.b).j(new nv2(this, pairI, ii2Var));
        }
    }
}
