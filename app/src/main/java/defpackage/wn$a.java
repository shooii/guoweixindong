package defpackage;

import com.umeng.analytics.pro.bc;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class wn$a {
    public final String a;
    public final char[] b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final byte[] g;
    public final boolean[] h;
    public final boolean i;

    public wn$a(String str, char[] cArr, byte[] bArr, boolean z) {
        this.a = (String) fw3.n(str);
        this.b = (char[]) fw3.n(cArr);
        try {
            int iF = y92.f(cArr.length, RoundingMode.UNNECESSARY);
            this.d = iF;
            int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(iF);
            int i = 1 << (3 - iNumberOfTrailingZeros);
            this.e = i;
            this.f = iF >> iNumberOfTrailingZeros;
            this.c = cArr.length - 1;
            this.g = bArr;
            boolean[] zArr = new boolean[i];
            for (int i2 = 0; i2 < this.f; i2++) {
                zArr[y92.c(i2 * 8, this.d, RoundingMode.CEILING)] = true;
            }
            this.h = zArr;
            this.i = z;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
        }
    }

    public static /* synthetic */ char[] a(wn$a wn_a) {
        return wn_a.b;
    }

    public static byte[] b(char[] cArr) {
        byte[] bArr = new byte[bc.d];
        Arrays.fill(bArr, (byte) -1);
        for (int i = 0; i < cArr.length; i++) {
            char c = cArr[i];
            boolean z = true;
            fw3.f(c < 128, "Non-ASCII character: %s", c);
            if (bArr[c] != -1) {
                z = false;
            }
            fw3.f(z, "Duplicate character: %s", c);
            bArr[c] = (byte) i;
        }
        return bArr;
    }

    public char c(int i) {
        return this.b[i];
    }

    public final boolean d() {
        for (char c : this.b) {
            if (de.c(c)) {
                return true;
            }
        }
        return false;
    }

    public final boolean e() {
        for (char c : this.b) {
            if (de.d(c)) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof wn$a) {
            wn$a wn_a = (wn$a) obj;
            if (this.i == wn_a.i && Arrays.equals(this.b, wn_a.b)) {
                return true;
            }
        }
        return false;
    }

    public wn$a f() {
        if (this.i) {
            return this;
        }
        byte[] bArr = this.g;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i = 65;
        while (true) {
            if (i > 90) {
                return new wn$a(this.a + ".ignoreCase()", this.b, bArrCopyOf, true);
            }
            int i2 = i | 32;
            byte[] bArr2 = this.g;
            byte b = bArr2[i];
            byte b2 = bArr2[i2];
            if (b == -1) {
                bArrCopyOf[i] = b2;
            } else {
                fw3.u(b2 == -1, "Can't ignoreCase() since '%s' and '%s' encode different values", (char) i, (char) i2);
                bArrCopyOf[i2] = b;
            }
            i++;
        }
    }

    public wn$a g() {
        if (!e()) {
            return this;
        }
        fw3.t(!d(), "Cannot call lowerCase() on a mixed-case alphabet");
        char[] cArr = new char[this.b.length];
        int i = 0;
        while (true) {
            char[] cArr2 = this.b;
            if (i >= cArr2.length) {
                break;
            }
            cArr[i] = de.e(cArr2[i]);
            i++;
        }
        wn$a wn_a = new wn$a(this.a + ".lowerCase()", cArr);
        return this.i ? wn_a.f() : wn_a;
    }

    public boolean h(char c) {
        byte[] bArr = this.g;
        return c < bArr.length && bArr[c] != -1;
    }

    public int hashCode() {
        return Arrays.hashCode(this.b) + (this.i ? 1231 : 1237);
    }

    public String toString() {
        return this.a;
    }

    public wn$a(String str, char[] cArr) {
        this(str, cArr, b(cArr), false);
    }
}
