package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.graphics.Rect;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fd5$b {
    public boolean b;
    public boolean c;
    public int[] d;
    public int e;
    public int f;
    public Rect g;
    public final int[] a = new int[4];
    public int h = -1;
    public int i = -1;

    public static /* synthetic */ void a(fd5$b fd5_b, op3 op3Var) {
        fd5_b.n(op3Var);
    }

    public static int c(int[] iArr, int i) {
        return (i < 0 || i >= iArr.length) ? iArr[0] : iArr[i];
    }

    public static int d(String str) {
        try {
            return Integer.parseInt(str, 16);
        } catch (RuntimeException e) {
            nn2.i("VobsubParser", "Parsing color failed", e);
            return 0;
        }
    }

    public static void m(np3 np3Var, int i, fd5$b$a fd5_b_a) {
        int iH = 0;
        for (int i2 = 1; iH < i2 && i2 <= 64; i2 <<= 2) {
            if (np3Var.b() < 4) {
                fd5_b_a.a = -1;
                fd5_b_a.b = 0;
                return;
            }
            iH = (iH << 4) | np3Var.h(4);
        }
        fd5_b_a.a = iH & 3;
        if (iH >= 4) {
            i = iH >> 2;
        }
        fd5_b_a.b = i;
    }

    public static int p(int i, int i2) {
        return (i & 16777215) | ((i2 * 17) << 24);
    }

    public vl0 b(op3 op3Var) {
        Rect rect;
        if (this.d == null || !this.b || !this.c || (rect = this.g) == null || this.h == -1 || this.i == -1 || rect.width() < 2 || this.g.height() < 2) {
            return null;
        }
        Rect rect2 = this.g;
        int[] iArr = new int[rect2.width() * rect2.height()];
        np3 np3Var = new np3();
        op3Var.f0(this.h);
        np3Var.m(op3Var);
        l(np3Var, true, rect2, iArr);
        op3Var.f0(this.i);
        np3Var.m(op3Var);
        l(np3Var, false, rect2, iArr);
        return new vl0$b().f(Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap$Config.ARGB_8888)).k(rect2.left / this.e).l(0).h(rect2.top / this.f, 0).i(0).n(rect2.width() / this.e).g(rect2.height() / this.f).a();
    }

    public final boolean e(op3 op3Var) {
        int iQ = op3Var.Q();
        if (iQ == 255) {
            return false;
        }
        switch (iQ) {
            case 0:
            case 1:
            case 2:
                return true;
            case 3:
                return h(op3Var);
            case 4:
                return f(op3Var);
            case 5:
                return g(op3Var);
            case 6:
                return i(op3Var);
            default:
                nn2.h("VobsubParser", "Unrecognized command: " + iQ);
                return false;
        }
    }

    public final boolean f(op3 op3Var) {
        if (op3Var.a() < 2) {
            nn2.h("VobsubParser", "Incomplete alpha command");
            return false;
        }
        if (!this.c) {
            nn2.h("VobsubParser", "Ignoring alpha command before color command");
            return false;
        }
        int iQ = op3Var.Q();
        int iQ2 = op3Var.Q();
        int[] iArr = this.a;
        iArr[3] = p(iArr[3], iQ >> 4);
        int[] iArr2 = this.a;
        iArr2[2] = p(iArr2[2], iQ & 15);
        int[] iArr3 = this.a;
        iArr3[1] = p(iArr3[1], iQ2 >> 4);
        int[] iArr4 = this.a;
        iArr4[0] = p(iArr4[0], iQ2 & 15);
        return true;
    }

    public final boolean g(op3 op3Var) {
        if (op3Var.a() < 6) {
            nn2.h("VobsubParser", "Incomplete area command");
            return false;
        }
        int iQ = op3Var.Q();
        int iQ2 = op3Var.Q();
        int i = (iQ << 4) | (iQ2 >> 4);
        int iQ3 = ((iQ2 & 15) << 8) | op3Var.Q();
        int iQ4 = op3Var.Q();
        int iQ5 = op3Var.Q();
        this.g = new Rect(i, (iQ4 << 4) | (iQ5 >> 4), iQ3 + 1, (op3Var.Q() | ((iQ5 & 15) << 8)) + 1);
        return true;
    }

    public final boolean h(op3 op3Var) {
        if (op3Var.a() < 2) {
            nn2.h("VobsubParser", "Incomplete color command");
            return false;
        }
        int iQ = op3Var.Q();
        int iQ2 = op3Var.Q();
        this.a[3] = c(this.d, iQ >> 4);
        this.a[2] = c(this.d, iQ & 15);
        this.a[1] = c(this.d, iQ2 >> 4);
        this.a[0] = c(this.d, iQ2 & 15);
        this.c = true;
        return true;
    }

    public final boolean i(op3 op3Var) {
        if (op3Var.a() < 4) {
            nn2.h("VobsubParser", "Incomplete offsets command");
            return false;
        }
        this.h = op3Var.Y();
        this.i = op3Var.Y();
        return true;
    }

    public final boolean j(op3 op3Var, int i) {
        boolean z = false;
        if (op3Var.a() < 4) {
            return false;
        }
        int iG = op3Var.g();
        op3Var.g0(2);
        int iY = i + op3Var.Y();
        boolean zE = true;
        if (iY != iG && iY < op3Var.j()) {
            z = true;
        }
        int iJ = z ? iY : op3Var.j();
        while (op3Var.g() < iJ && zE) {
            zE = e(op3Var);
        }
        if (z) {
            op3Var.f0(iY);
        }
        return z;
    }

    public void k(String str) {
        for (String str2 : f85.h1(str.trim(), "\\r?\\n")) {
            if (str2.startsWith("palette: ")) {
                String[] strArrH1 = f85.h1(str2.substring(9), ",");
                this.d = new int[strArrH1.length];
                for (int i = 0; i < strArrH1.length; i++) {
                    this.d[i] = d(strArrH1[i].trim());
                }
            } else if (str2.startsWith("size: ")) {
                String[] strArrH2 = f85.h1(str2.substring(6).trim(), "x");
                if (strArrH2.length != 2) {
                    nn2.h("VobsubParser", "Ignoring malformed IDX size line: '" + str2 + "'");
                } else {
                    try {
                        this.e = Integer.parseInt(strArrH2[0]);
                        this.f = Integer.parseInt(strArrH2[1]);
                        this.b = true;
                    } catch (RuntimeException e) {
                        nn2.i("VobsubParser", "Parsing IDX failed", e);
                    }
                }
            }
        }
    }

    public final void l(np3 np3Var, boolean z, Rect rect, int[] iArr) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        int i = !z ? 1 : 0;
        int i2 = i * iWidth;
        fd5$b$a fd5_b_a = new fd5$b$a(null);
        while (true) {
            int i3 = 0;
            do {
                m(np3Var, iWidth, fd5_b_a);
                int iMin = Math.min(fd5_b_a.b, iWidth - i3);
                if (iMin > 0) {
                    int i4 = i2 + iMin;
                    Arrays.fill(iArr, i2, i4, this.a[fd5_b_a.a]);
                    i3 += iMin;
                    i2 = i4;
                }
            } while (i3 < iWidth);
            i += 2;
            if (i >= iHeight) {
                return;
            }
            i2 = i * iWidth;
            np3Var.c();
        }
    }

    public final void n(op3 op3Var) {
        if (this.d == null) {
            nn2.h("VobsubParser", "Skipping SPU (no palette)");
        } else {
            if (!this.b) {
                nn2.h("VobsubParser", "Skipping SPU (no plane)");
                return;
            }
            int iG = op3Var.g() - 2;
            op3Var.f0(op3Var.Y() + iG);
            while (j(op3Var, iG)) {
            }
        }
    }

    public void o() {
        this.c = false;
        this.g = null;
        this.h = -1;
        this.i = -1;
    }
}
