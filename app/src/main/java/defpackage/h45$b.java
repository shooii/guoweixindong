package defpackage;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h45$b implements vd4 {
    public final np3 a = new np3(new byte[5]);
    public final SparseArray b = new SparseArray();
    public final SparseIntArray c = new SparseIntArray();
    public final int d;
    public final /* synthetic */ h45 e;

    public h45$b(h45 h45Var, int i) {
        this.e = h45Var;
        this.d = i;
    }

    @Override // defpackage.vd4
    public void a(op3 op3Var) {
        pz4 pz4Var;
        if (op3Var.Q() != 2) {
            return;
        }
        if (h45.n(this.e) == 1 || h45.n(this.e) == 2 || h45.i(this.e) == 1) {
            pz4Var = (pz4) h45.o(this.e).get(0);
        } else {
            pz4Var = new pz4(((pz4) h45.o(this.e).get(0)).d());
            h45.o(this.e).add(pz4Var);
        }
        if ((op3Var.Q() & 128) == 0) {
            return;
        }
        op3Var.g0(1);
        int iY = op3Var.Y();
        int i = 3;
        op3Var.g0(3);
        op3Var.t(this.a, 2);
        this.a.r(3);
        int i2 = 13;
        h45.p(this.e, this.a.h(13));
        op3Var.t(this.a, 2);
        int i3 = 4;
        this.a.r(4);
        op3Var.g0(this.a.h(12));
        if (h45.n(this.e) == 2 && h45.q(this.e) == null) {
            i45$b i45_b = new i45$b(21, null, 0, null, f85.f);
            h45 h45Var = this.e;
            h45.r(h45Var, h45.s(h45Var).b(21, i45_b));
            if (h45.q(this.e) != null) {
                h45.q(this.e).b(pz4Var, h45.t(this.e), new i45$d(iY, 21, 8192));
            }
        }
        this.b.clear();
        this.c.clear();
        int iA = op3Var.a();
        while (iA > 0) {
            op3Var.t(this.a, 5);
            int iH = this.a.h(8);
            this.a.r(i);
            int iH2 = this.a.h(i2);
            this.a.r(i3);
            int iH3 = this.a.h(12);
            i45$b i45_bC = c(op3Var, iH3);
            if (iH == 6 || iH == 5) {
                iH = i45_bC.a;
            }
            iA -= iH3 + 5;
            int i4 = h45.n(this.e) == 2 ? iH : iH2;
            if (!h45.u(this.e).get(i4)) {
                i45 i45VarQ = (h45.n(this.e) == 2 && iH == 21) ? h45.q(this.e) : h45.s(this.e).b(iH, i45_bC);
                if (h45.n(this.e) != 2 || iH2 < this.c.get(i4, 8192)) {
                    this.c.put(i4, iH2);
                    this.b.put(i4, i45VarQ);
                }
            }
            i = 3;
            i3 = 4;
            i2 = 13;
        }
        int size = this.c.size();
        for (int i5 = 0; i5 < size; i5++) {
            int iKeyAt = this.c.keyAt(i5);
            int iValueAt = this.c.valueAt(i5);
            h45.u(this.e).put(iKeyAt, true);
            h45.v(this.e).put(iValueAt, true);
            i45 i45Var = (i45) this.b.valueAt(i5);
            if (i45Var != null) {
                if (i45Var != h45.q(this.e)) {
                    i45Var.b(pz4Var, h45.t(this.e), new i45$d(iY, iKeyAt, 8192));
                }
                h45.h(this.e).put(iValueAt, i45Var);
            }
        }
        int iN = h45.n(this.e);
        h45 h45Var2 = this.e;
        if (iN == 2) {
            if (h45.j(h45Var2)) {
                return;
            }
            h45.t(this.e).m();
            h45.l(this.e, 0);
            h45.k(this.e, true);
            return;
        }
        h45.h(h45Var2).remove(this.d);
        h45 h45Var3 = this.e;
        h45.l(h45Var3, h45.n(h45Var3) == 1 ? 0 : h45.i(this.e) - 1);
        if (h45.i(this.e) == 0) {
            h45.t(this.e).m();
            h45.k(this.e, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    public final i45$b c(op3 op3Var, int i) {
        int i2;
        int iG = op3Var.g();
        int i3 = i + iG;
        int i4 = -1;
        String str = null;
        ArrayList arrayList = null;
        int iQ = 0;
        while (op3Var.g() < i3) {
            int iQ2 = op3Var.Q();
            int iG2 = op3Var.g() + op3Var.Q();
            if (iG2 > i3) {
                break;
            }
            if (iQ2 == 5) {
                long jS = op3Var.S();
                if (jS == 1094921523) {
                    i4 = 129;
                } else if (jS == 1161904947) {
                    i4 = 135;
                } else if (jS == 1094921524) {
                    i4 = 172;
                } else if (jS == 1212503619) {
                    i4 = 36;
                }
            } else if (iQ2 == 106) {
                i4 = 129;
            } else if (iQ2 == 122) {
                i4 = 135;
            } else if (iQ2 == 127) {
                int iQ3 = op3Var.Q();
                if (iQ3 == 21) {
                    i4 = 172;
                } else if (iQ3 == 14) {
                    i4 = 136;
                } else if (iQ3 == 33) {
                    i4 = 139;
                }
            } else {
                if (iQ2 == 123) {
                    i2 = 138;
                } else if (iQ2 == 10) {
                    String strTrim = op3Var.N(3).trim();
                    iQ = op3Var.Q();
                    str = strTrim;
                } else if (iQ2 == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (op3Var.g() < iG2) {
                        String strTrim2 = op3Var.N(3).trim();
                        int iQ4 = op3Var.Q();
                        byte[] bArr = new byte[4];
                        op3Var.u(bArr, 0, 4);
                        arrayList2.add(new i45$a(strTrim2, iQ4, bArr));
                    }
                    arrayList = arrayList2;
                    i4 = 89;
                } else if (iQ2 == 111) {
                    i2 = 257;
                }
                i4 = i2;
            }
            op3Var.g0(iG2 - op3Var.g());
        }
        op3Var.f0(i3);
        return new i45$b(i4, str, iQ, arrayList, Arrays.copyOfRange(op3Var.f(), iG, i3));
    }

    @Override // defpackage.vd4
    public void b(pz4 pz4Var, pd1 pd1Var, i45$d i45_d) {
    }
}
