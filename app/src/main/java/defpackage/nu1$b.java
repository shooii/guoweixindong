package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nu1$b {
    public final g25 a;
    public h25 d;
    public eu0 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public final zr1 j;
    public boolean m;
    public final c25 b = new c25();
    public final op3 c = new op3();
    public final op3 k = new op3(1);
    public final op3 l = new op3();

    public nu1$b(g25 g25Var, h25 h25Var, eu0 eu0Var, zr1 zr1Var) {
        this.a = g25Var;
        this.d = h25Var;
        this.e = eu0Var;
        this.j = zr1Var;
        j(h25Var, eu0Var);
    }

    public static /* synthetic */ boolean a(nu1$b nu1_b) {
        return nu1_b.m;
    }

    public static /* synthetic */ boolean b(nu1$b nu1_b, boolean z) {
        nu1_b.m = z;
        return z;
    }

    public int c() {
        int i;
        if (this.m) {
            i = this.b.k[this.f] ? 1 : 0;
        } else {
            i = this.d.g[this.f];
        }
        return g() != null ? 1073741824 | i : i;
    }

    public long d() {
        return !this.m ? this.d.c[this.f] : this.b.g[this.h];
    }

    public long e() {
        return !this.m ? this.d.f[this.f] : this.b.c(this.f);
    }

    public int f() {
        return !this.m ? this.d.d[this.f] : this.b.i[this.f];
    }

    public b25 g() {
        if (!this.m) {
            return null;
        }
        int i = ((eu0) f85.h(this.b.a)).a;
        b25 b25VarB = this.b.n;
        if (b25VarB == null) {
            b25VarB = this.d.a.b(i);
        }
        if (b25VarB == null || !b25VarB.a) {
            return null;
        }
        return b25VarB;
    }

    public boolean h() {
        this.f++;
        if (!this.m) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.h;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public int i(int i, int i2) {
        op3 op3Var;
        b25 b25VarG = g();
        if (b25VarG == null) {
            return 0;
        }
        int length = b25VarG.d;
        if (length != 0) {
            op3Var = this.b.o;
        } else {
            byte[] bArr = (byte[]) f85.h(b25VarG.e);
            this.l.d0(bArr, bArr.length);
            op3 op3Var2 = this.l;
            length = bArr.length;
            op3Var = op3Var2;
        }
        boolean zG = this.b.g(this.f);
        boolean z = zG || i2 != 0;
        this.k.f()[0] = (byte) ((z ? 128 : 0) | length);
        this.k.f0(0);
        this.a.c(this.k, 1, 1);
        this.a.c(op3Var, length, 1);
        if (!z) {
            return length + 1;
        }
        if (!zG) {
            this.c.b0(8);
            byte[] bArrF = this.c.f();
            bArrF[0] = 0;
            bArrF[1] = 1;
            bArrF[2] = (byte) ((i2 >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArrF[3] = (byte) (i2 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArrF[4] = (byte) ((i >> 24) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArrF[5] = (byte) ((i >> 16) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArrF[6] = (byte) ((i >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArrF[7] = (byte) (i & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            this.a.c(this.c, 8, 1);
            return length + 9;
        }
        op3 op3Var3 = this.b.o;
        int iY = op3Var3.Y();
        op3Var3.g0(-2);
        int i3 = (iY * 6) + 2;
        if (i2 != 0) {
            this.c.b0(i3);
            byte[] bArrF2 = this.c.f();
            op3Var3.u(bArrF2, 0, i3);
            int i4 = (((bArrF2[2] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArrF2[3] & Command.INFO_MAX_PACKET_SIZE)) + i2;
            bArrF2[2] = (byte) ((i4 >> 8) & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            bArrF2[3] = (byte) (i4 & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
            op3Var3 = this.c;
        }
        this.a.c(op3Var3, i3, 1);
        return length + 1 + i3;
    }

    public void j(h25 h25Var, eu0 eu0Var) {
        this.d = h25Var;
        this.e = eu0Var;
        this.a.g(this.j);
        k();
    }

    public void k() {
        this.b.f();
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.m = false;
    }

    public void l(long j) {
        int i = this.f;
        while (true) {
            c25 c25Var = this.b;
            if (i >= c25Var.f || c25Var.c(i) > j) {
                return;
            }
            if (this.b.k[i]) {
                this.i = i;
            }
            i++;
        }
    }

    public void m() {
        b25 b25VarG = g();
        if (b25VarG == null) {
            return;
        }
        op3 op3Var = this.b.o;
        int i = b25VarG.d;
        if (i != 0) {
            op3Var.g0(i);
        }
        if (this.b.g(this.f)) {
            op3Var.g0(op3Var.Y() * 6);
        }
    }

    public void n(w31 w31Var) {
        b25 b25VarB = this.d.a.b(((eu0) f85.h(this.b.a)).a);
        this.a.g(this.j.b().c0(w31Var.b(b25VarB != null ? b25VarB.b : null)).P());
    }
}
