package defpackage;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i3$a {
    public static final String m = f85.A0(0);
    public static final String n = f85.A0(1);
    public static final String o = f85.A0(2);
    public static final String p = f85.A0(3);
    public static final String q = f85.A0(4);
    public static final String r = f85.A0(5);
    public static final String s = f85.A0(6);
    public static final String t = f85.A0(7);
    public static final String u = f85.A0(8);
    public static final String v = f85.A0(9);
    public static final String w = f85.A0(10);
    public static final String x = f85.A0(11);
    public final long a;
    public final int b;
    public final int c;
    public final Uri[] d;
    public final eu2[] e;
    public final int[] f;
    public final long[] g;
    public final String[] h;
    public final i3$b[] i;
    public final long j;
    public final boolean k;
    public final boolean l;

    public i3$a(long j, int i, int i2, int[] iArr, eu2[] eu2VarArr, long[] jArr, long j2, boolean z, String[] strArr, i3$b[] i3_bArr, boolean z2) {
        int i3 = 0;
        fw3.d(iArr.length == eu2VarArr.length);
        fw3.d(iArr.length == i3_bArr.length);
        this.a = j;
        this.b = i;
        this.c = i2;
        this.f = iArr;
        this.e = eu2VarArr;
        this.g = jArr;
        this.j = j2;
        this.k = z;
        this.d = new Uri[eu2VarArr.length];
        while (true) {
            Uri[] uriArr = this.d;
            if (i3 >= uriArr.length) {
                this.h = strArr;
                this.i = i3_bArr;
                this.l = z2;
                return;
            } else {
                eu2 eu2Var = eu2VarArr[i3];
                uriArr[i3] = eu2Var == null ? null : ((eu2$h) fw3.n(eu2Var.b)).a;
                i3++;
            }
        }
    }

    public static long[] a(long[] jArr, int i) {
        int length = jArr.length;
        int iMax = Math.max(i, length);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
        Arrays.fill(jArrCopyOf, length, iMax, -9223372036854775807L);
        return jArrCopyOf;
    }

    public static i3$b[] b(i3$b[] i3_bArr, int i) {
        return (i3$b[]) Arrays.copyOf(i3_bArr, Math.max(i, i3_bArr.length));
    }

    public static int[] c(int[] iArr, int i) {
        int length = iArr.length;
        int iMax = Math.max(i, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        return iArrCopyOf;
    }

    public int d() {
        return e(-1);
    }

    public int e(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.f;
            if (i3 >= iArr.length || this.k || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i3$a.class == obj.getClass()) {
            i3$a i3_a = (i3$a) obj;
            if (this.a == i3_a.a && this.b == i3_a.b && this.c == i3_a.c && Arrays.equals(this.e, i3_a.e) && Arrays.equals(this.f, i3_a.f) && Arrays.equals(this.g, i3_a.g) && this.j == i3_a.j && this.k == i3_a.k && Arrays.equals(this.h, i3_a.h) && Arrays.equals(this.i, i3_a.i) && this.l == i3_a.l) {
                return true;
            }
        }
        return false;
    }

    public boolean f() {
        if (this.b == -1) {
            return true;
        }
        for (int i = 0; i < this.b; i++) {
            int i2 = this.f[i];
            if (i2 == 0 || i2 == 1) {
                return true;
            }
        }
        return false;
    }

    public boolean g() {
        return this.l && this.a == Long.MIN_VALUE && this.b == -1;
    }

    public boolean h() {
        return this.b == -1 || d() < this.b;
    }

    public int hashCode() {
        int i = ((this.b * 31) + this.c) * 31;
        long j = this.a;
        int iHashCode = (((((((i + ((int) (j ^ (j >>> 32)))) * 31) + Arrays.hashCode(this.e)) * 31) + Arrays.hashCode(this.f)) * 31) + Arrays.hashCode(this.g)) * 31;
        long j2 = this.j;
        return ((((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.k ? 1 : 0)) * 31) + Arrays.hashCode(this.h)) * 31) + Arrays.hashCode(this.i)) * 31) + (this.l ? 1 : 0);
    }

    public i3$a i(int i) {
        int[] iArrC = c(this.f, i);
        long[] jArrA = a(this.g, i);
        return new i3$a(this.a, i, this.c, iArrC, (eu2[]) Arrays.copyOf(this.e, i), jArrA, this.j, this.k, (String[]) Arrays.copyOf(this.h, i), b(this.i, i), this.l);
    }

    public i3$a(long j) {
        this(j, -1, -1, new int[0], new eu2[0], new long[0], 0L, false, new String[0], new i3$b[0], false);
    }
}
