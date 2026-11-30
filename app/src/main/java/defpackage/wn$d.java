package defpackage;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class wn$d extends wn {
    public final wn$a f;
    public final Character g;
    public volatile wn h;

    public wn$d(wn$a wn_a, Character ch) {
        this.f = (wn$a) fw3.n(wn_a);
        fw3.j(ch == null || !wn_a.h(ch.charValue()), "Padding character %s was already in alphabet", ch);
        this.g = ch;
    }

    @Override // defpackage.wn
    public void d(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        fw3.n(appendable);
        fw3.r(i, i + i2, bArr.length);
        int i3 = 0;
        while (i3 < i2) {
            g(appendable, bArr, i + i3, Math.min(this.f.f, i2 - i3));
            i3 += this.f.f;
        }
    }

    @Override // defpackage.wn
    public wn e() {
        wn wnVarH = this.h;
        if (wnVarH == null) {
            wn$a wn_aG = this.f.g();
            wnVarH = wn_aG == this.f ? this : h(wn_aG, this.g);
            this.h = wnVarH;
        }
        return wnVarH;
    }

    public boolean equals(Object obj) {
        if (obj instanceof wn$d) {
            wn$d wn_d = (wn$d) obj;
            if (this.f.equals(wn_d.f) && Objects.equals(this.g, wn_d.g)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wn
    public int f(int i) {
        wn$a wn_a = this.f;
        return wn_a.e * y92.c(i, wn_a.f, RoundingMode.CEILING);
    }

    public void g(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        fw3.n(appendable);
        fw3.r(i, i + i2, bArr.length);
        int i3 = 0;
        fw3.d(i2 <= this.f.f);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | ((long) (bArr[i + i4] & 255))) << 8;
        }
        int i5 = ((i2 + 1) * 8) - this.f.d;
        while (i3 < i2 * 8) {
            wn$a wn_a = this.f;
            appendable.append(wn_a.c(((int) (j >>> (i5 - i3))) & wn_a.c));
            i3 += this.f.d;
        }
        if (this.g != null) {
            while (i3 < this.f.f * 8) {
                appendable.append(this.g.charValue());
                i3 += this.f.d;
            }
        }
    }

    public wn h(wn$a wn_a, Character ch) {
        return new wn$d(wn_a, ch);
    }

    public int hashCode() {
        return Objects.hashCode(this.g) ^ this.f.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.f);
        if (8 % this.f.d != 0) {
            if (this.g == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.g);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public wn$d(String str, String str2, Character ch) {
        this(new wn$a(str, str2.toCharArray()), ch);
    }
}
