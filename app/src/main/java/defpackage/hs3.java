package defpackage;

import com.alibaba.fastjson.parser.JSONToken;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hs3 implements eq4 {
    public final op3 a = new op3();
    public final op3 b = new op3();
    public final hs3$a c = new hs3$a();
    public Inflater d;

    public static vl0 c(op3 op3Var, hs3$a hs3_a) {
        int iJ = op3Var.j();
        int iQ = op3Var.Q();
        int iY = op3Var.Y();
        int iG = op3Var.g() + iY;
        vl0 vl0VarD = null;
        if (iG > iJ) {
            op3Var.f0(iJ);
            return null;
        }
        if (iQ != 128) {
            switch (iQ) {
                case 20:
                    hs3$a.a(hs3_a, op3Var, iY);
                    break;
                case JSONToken.SET /* 21 */:
                    hs3$a.b(hs3_a, op3Var, iY);
                    break;
                case JSONToken.TREE_SET /* 22 */:
                    hs3$a.c(hs3_a, op3Var, iY);
                    break;
            }
        } else {
            vl0VarD = hs3_a.d();
            hs3_a.h();
        }
        op3Var.f0(iG);
        return vl0VarD;
    }

    @Override // defpackage.eq4
    public void a(byte[] bArr, int i, int i2, eq4$b eq4_b, wj0 wj0Var) {
        this.a.d0(bArr, i2 + i);
        this.a.f0(i);
        Inflater inflater = this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (f85.M0(this.a, this.b, inflater)) {
            this.a.d0(this.b.f(), this.b.j());
        }
        this.c.h();
        ArrayList arrayList = new ArrayList();
        while (this.a.a() >= 3) {
            vl0 vl0VarC = c(this.a, this.c);
            if (vl0VarC != null) {
                arrayList.add(vl0VarC);
            }
        }
        wj0Var.accept(new dm0(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
