package defpackage;

import com.bluetrum.utils.BluetoothUtils;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class m41 implements x61 {
    public final op3 a;
    public final String c;
    public final int d;
    public final String e;
    public String f;
    public g25 g;
    public int i;
    public int j;
    public long k;
    public zr1 l;
    public int m;
    public int n;
    public int h = 0;
    public long q = -9223372036854775807L;
    public final AtomicInteger b = new AtomicInteger();
    public int o = -1;
    public int p = -1;

    public m41(String str, int i, int i2, String str2) {
        this.a = new op3(new byte[i2]);
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    private boolean b(op3 op3Var, byte[] bArr, int i) {
        int iMin = Math.min(op3Var.a(), i - this.i);
        op3Var.u(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) throws rp3 {
        fw3.n(this.g);
        while (op3Var.a() > 0) {
            switch (this.h) {
                case 0:
                    if (j(op3Var)) {
                        int i = this.n;
                        if (i == 3 || i == 4) {
                            this.h = 4;
                        } else if (i != 1) {
                            this.h = 2;
                        } else {
                            this.h = 1;
                        }
                    }
                    break;
                case 1:
                    if (b(op3Var, this.a.f(), 18)) {
                        g();
                        this.a.f0(0);
                        this.g.a(this.a, 18);
                        this.h = 6;
                    }
                    break;
                case 2:
                    if (b(op3Var, this.a.f(), 7)) {
                        this.o = n41.k(this.a.f());
                        this.h = 3;
                    }
                    break;
                case 3:
                    if (b(op3Var, this.a.f(), this.o)) {
                        h();
                        this.a.f0(0);
                        this.g.a(this.a, this.o);
                        this.h = 6;
                    }
                    break;
                case 4:
                    if (b(op3Var, this.a.f(), 6)) {
                        int iM = n41.m(this.a.f());
                        this.p = iM;
                        int i2 = this.i;
                        if (i2 > iM) {
                            int i3 = i2 - iM;
                            this.i = i2 - i3;
                            op3Var.f0(op3Var.g() - i3);
                        }
                        this.h = 5;
                    }
                    break;
                case 5:
                    if (b(op3Var, this.a.f(), this.p)) {
                        i();
                        this.a.f0(0);
                        this.g.a(this.a, this.p);
                        this.h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(op3Var.a(), this.m - this.i);
                    this.g.a(op3Var, iMin);
                    int i4 = this.i + iMin;
                    this.i = i4;
                    if (i4 == this.m) {
                        fw3.s(this.q != -9223372036854775807L);
                        this.g.b(this.q, this.n == 4 ? 0 : 1, this.m, 0, null);
                        this.q += this.k;
                        this.h = 0;
                    }
                    break;
                default:
                    mq5.a();
                    return;
            }
        }
    }

    @Override // defpackage.x61
    public void c() {
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.q = -9223372036854775807L;
        this.b.set(0);
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.f = i45_d.b();
        this.g = pd1Var.q(i45_d.c(), 1);
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.q = j;
    }

    public final void g() {
        byte[] bArrF = this.a.f();
        if (this.l == null) {
            zr1 zr1VarI = n41.i(bArrF, this.f, this.c, this.d, this.e, null);
            this.l = zr1VarI;
            this.g.g(zr1VarI);
        }
        this.m = n41.b(bArrF);
        this.k = qc2.e(f85.X0(n41.h(bArrF), this.l.H));
    }

    public final void h() throws rp3 {
        n41$b n41_bJ = n41.j(this.a.f());
        k(n41_bJ);
        this.m = n41_bJ.d;
        long j = n41_bJ.e;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        this.k = j;
    }

    public final void i() throws rp3 {
        n41$b n41_bL = n41.l(this.a.f(), this.b);
        if (this.n == 3) {
            k(n41_bL);
        }
        this.m = n41_bL.d;
        long j = n41_bL.e;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        this.k = j;
    }

    public final boolean j(op3 op3Var) {
        while (op3Var.a() > 0) {
            int i = this.j << 8;
            this.j = i;
            int iQ = i | op3Var.Q();
            this.j = iQ;
            int iC = n41.c(iQ);
            this.n = iC;
            if (iC != 0) {
                byte[] bArrF = this.a.f();
                int i2 = this.j;
                bArrF[0] = (byte) ((i2 >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                bArrF[1] = (byte) ((i2 >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                bArrF[2] = (byte) ((i2 >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                bArrF[3] = (byte) (i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
                this.i = 4;
                this.j = 0;
                return true;
            }
        }
        return false;
    }

    public final void k(n41$b n41_b) {
        int i;
        int i2 = n41_b.b;
        if (i2 == -2147483647 || (i = n41_b.c) == -1) {
            return;
        }
        zr1 zr1Var = this.l;
        if (zr1Var != null && i == zr1Var.G && i2 == zr1Var.H && Objects.equals(n41_b.a, zr1Var.o)) {
            return;
        }
        zr1 zr1Var2 = this.l;
        zr1 zr1VarP = (zr1Var2 == null ? new zr1$b() : zr1Var2.b()).j0(this.f).W(this.e).y0(n41_b.a).T(n41_b.c).z0(n41_b.b).n0(this.c).w0(this.d).P();
        this.l = zr1VarP;
        this.g.g(zr1VarP);
    }

    @Override // defpackage.x61
    public void d(boolean z) {
    }
}
