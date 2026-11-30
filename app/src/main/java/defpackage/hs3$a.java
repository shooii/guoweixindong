package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import com.bluetrum.utils.BluetoothUtils;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hs3$a {
    public final op3 a = new op3();
    public final int[] b = new int[256];
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public static /* synthetic */ void a(hs3$a hs3_a, op3 op3Var, int i) {
        hs3_a.g(op3Var, i);
    }

    public static /* synthetic */ void b(hs3$a hs3_a, op3 op3Var, int i) {
        hs3_a.e(op3Var, i);
    }

    public static /* synthetic */ void c(hs3$a hs3_a, op3 op3Var, int i) {
        hs3_a.f(op3Var, i);
    }

    public vl0 d() {
        int i;
        if (this.d == 0 || this.e == 0 || this.h == 0 || this.i == 0 || this.a.j() == 0 || this.a.g() != this.a.j() || !this.c) {
            return null;
        }
        this.a.f0(0);
        int i2 = this.h * this.i;
        int[] iArr = new int[i2];
        int i3 = 0;
        while (i3 < i2) {
            int iQ = this.a.Q();
            if (iQ != 0) {
                i = i3 + 1;
                iArr[i3] = this.b[iQ];
            } else {
                int iQ2 = this.a.Q();
                if (iQ2 != 0) {
                    int iQ3 = (iQ2 & 64) == 0 ? iQ2 & 63 : ((iQ2 & 63) << 8) | this.a.Q();
                    int i4 = iQ2 & 128;
                    int[] iArr2 = this.b;
                    i = iQ3 + i3;
                    Arrays.fill(iArr, i3, i, i4 == 0 ? iArr2[0] : iArr2[this.a.Q()]);
                }
            }
            i3 = i;
        }
        return new vl0$b().f(Bitmap.createBitmap(iArr, this.h, this.i, Bitmap$Config.ARGB_8888)).k(this.f / this.d).l(0).h(this.g / this.e, 0).i(0).n(this.h / this.d).g(this.i / this.e).a();
    }

    public final void e(op3 op3Var, int i) {
        int iT;
        if (i < 4) {
            return;
        }
        op3Var.g0(3);
        int i2 = i - 4;
        if ((op3Var.Q() & 128) != 0) {
            if (i2 < 7 || (iT = op3Var.T()) < 4) {
                return;
            }
            this.h = op3Var.Y();
            this.i = op3Var.Y();
            this.a.b0(iT - 4);
            i2 = i - 11;
        }
        int iG = this.a.g();
        int iJ = this.a.j();
        if (iG >= iJ || i2 <= 0) {
            return;
        }
        int iMin = Math.min(i2, iJ - iG);
        op3Var.u(this.a.f(), iG, iMin);
        this.a.f0(iG + iMin);
    }

    public final void f(op3 op3Var, int i) {
        if (i < 19) {
            return;
        }
        this.d = op3Var.Y();
        this.e = op3Var.Y();
        op3Var.g0(11);
        this.f = op3Var.Y();
        this.g = op3Var.Y();
    }

    public final void g(op3 op3Var, int i) {
        if (i % 5 != 2) {
            return;
        }
        op3Var.g0(2);
        Arrays.fill(this.b, 0);
        int i2 = i / 5;
        for (int i3 = 0; i3 < i2; i3++) {
            int iQ = op3Var.Q();
            int iQ2 = op3Var.Q();
            int iQ3 = op3Var.Q();
            int iQ4 = op3Var.Q();
            double d = iQ2;
            double d2 = iQ3 - 128;
            double d3 = iQ4 - 128;
            this.b[iQ] = (f85.n((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 8) | (op3Var.Q() << 24) | (f85.n((int) ((1.402d * d2) + d), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA) << 16) | f85.n((int) (d + (d3 * 1.772d)), 0, BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);
        }
        this.c = true;
    }

    public void h() {
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.a.b0(0);
        this.c = false;
    }
}
