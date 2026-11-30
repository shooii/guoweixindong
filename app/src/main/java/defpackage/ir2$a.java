package defpackage;

import androidx.media3.exoplayer.q;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ir2$a {
    public final int a;
    public final String[] b;
    public final int[] c;
    public final e25[] d;
    public final int[] e;
    public final int[][][] f;
    public final e25 g;

    public ir2$a(String[] strArr, int[] iArr, e25[] e25VarArr, int[] iArr2, int[][][] iArr3, e25 e25Var) {
        this.b = strArr;
        this.c = iArr;
        this.d = e25VarArr;
        this.f = iArr3;
        this.e = iArr2;
        this.g = e25Var;
        this.a = iArr.length;
    }

    public int a(int i, int i2, boolean z) {
        int i3 = this.d[i].a(i2).a;
        int[] iArr = new int[i3];
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int iG = g(i, i2, i5);
            if (iG == 4 || (z && iG == 3)) {
                iArr[i4] = i5;
                i4++;
            }
        }
        return b(i, i2, Arrays.copyOf(iArr, i4));
    }

    public int b(int i, int i2, int[] iArr) {
        int i3 = 0;
        int iMin = 16;
        String str = null;
        boolean z = false;
        int i4 = 0;
        while (i3 < iArr.length) {
            String str2 = this.d[i].a(i2).a(iArr[i3]).o;
            int i5 = i4 + 1;
            if (i4 == 0) {
                str = str2;
            } else {
                z |= !Objects.equals(str, str2);
            }
            iMin = Math.min(iMin, q.s(this.f[i][i2][i3]));
            i3++;
            i4 = i5;
        }
        return z ? Math.min(iMin, this.e[i]) : iMin;
    }

    public int c(int i, int i2, int i3) {
        return this.f[i][i2][i3];
    }

    public int d() {
        return this.a;
    }

    public int e(int i) {
        return this.c[i];
    }

    public e25 f(int i) {
        return this.d[i];
    }

    public int g(int i, int i2, int i3) {
        return q.R(c(i, i2, i3));
    }

    public e25 h() {
        return this.g;
    }
}
