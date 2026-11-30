package defpackage;

import com.bluetrum.utils.BluetoothUtils;
import com.google.common.collect.p;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class he5 extends fn4 {
    public he5$a n;
    public int o;
    public boolean p;
    public ie5$c q;
    public ie5$a r;

    public static void n(op3 op3Var, long j) {
        if (op3Var.b() < op3Var.j() + 4) {
            op3Var.c0(Arrays.copyOf(op3Var.f(), op3Var.j() + 4));
        } else {
            op3Var.e0(op3Var.j() + 4);
        }
        byte[] bArrF = op3Var.f();
        bArrF[op3Var.j() - 4] = (byte) (j & 255);
        bArrF[op3Var.j() - 3] = (byte) ((j >>> 8) & 255);
        bArrF[op3Var.j() - 2] = (byte) ((j >>> 16) & 255);
        bArrF[op3Var.j() - 1] = (byte) ((j >>> 24) & 255);
    }

    public static int o(byte b, he5$a he5_a) {
        boolean z = he5_a.d[p(b, he5_a.e, 1)].a;
        ie5$c ie5_c = he5_a.a;
        return !z ? ie5_c.g : ie5_c.h;
    }

    public static int p(byte b, int i, int i2) {
        return (b >> i2) & (BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA >>> (8 - i));
    }

    public static boolean r(op3 op3Var) {
        try {
            return ie5.o(1, op3Var, true);
        } catch (rp3 unused) {
            return false;
        }
    }

    @Override // defpackage.fn4
    public void e(long j) {
        super.e(j);
        this.p = j != 0;
        ie5$c ie5_c = this.q;
        this.o = ie5_c != null ? ie5_c.g : 0;
    }

    @Override // defpackage.fn4
    public long f(op3 op3Var) {
        if ((op3Var.f()[0] & 1) == 1) {
            return -1L;
        }
        int iO = o(op3Var.f()[0], (he5$a) fw3.n(this.n));
        long j = this.p ? (this.o + iO) / 4 : 0;
        n(op3Var, j);
        this.p = true;
        this.o = iO;
        return j;
    }

    @Override // defpackage.fn4
    public boolean i(op3 op3Var, long j, fn4$b fn4_b) throws rp3 {
        if (this.n != null) {
            fw3.n(fn4_b.a);
            return false;
        }
        he5$a he5_aQ = q(op3Var);
        this.n = he5_aQ;
        if (he5_aQ == null) {
            return true;
        }
        ie5$c ie5_c = he5_aQ.a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(ie5_c.j);
        arrayList.add(he5_aQ.c);
        fn4_b.a = new zr1$b().W("audio/ogg").y0("audio/vorbis").S(ie5_c.e).t0(ie5_c.d).T(ie5_c.b).z0(ie5_c.c).k0(arrayList).r0(ie5.d(p.copyOf(he5_aQ.b.b))).P();
        return true;
    }

    @Override // defpackage.fn4
    public void l(boolean z) {
        super.l(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }

    public he5$a q(op3 op3Var) throws rp3 {
        ie5$c ie5_c = this.q;
        if (ie5_c == null) {
            this.q = ie5.l(op3Var);
            return null;
        }
        ie5$a ie5_a = this.r;
        if (ie5_a == null) {
            this.r = ie5.j(op3Var);
            return null;
        }
        byte[] bArr = new byte[op3Var.j()];
        System.arraycopy(op3Var.f(), 0, bArr, 0, op3Var.j());
        ie5$b[] ie5_bArrM = ie5.m(op3Var, ie5_c.b);
        return new he5$a(ie5_c, ie5_a, bArr, ie5_bArrM, ie5.b(ie5_bArrM.length - 1));
    }
}
