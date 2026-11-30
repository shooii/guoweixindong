package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class wn$c extends wn$d {
    public wn$c(wn$a wn_a, Character ch) {
        super(wn_a, ch);
        fw3.d(wn$a.a(wn_a).length == 64);
    }

    @Override // defpackage.wn$d, defpackage.wn
    public void d(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        fw3.n(appendable);
        int i3 = i + i2;
        fw3.r(i, i3, bArr.length);
        while (i2 >= 3) {
            int i4 = i + 2;
            int i5 = ((bArr[i + 1] & 255) << 8) | ((bArr[i] & 255) << 16);
            i += 3;
            int i6 = i5 | (bArr[i4] & 255);
            appendable.append(this.f.c(i6 >>> 18));
            appendable.append(this.f.c((i6 >>> 12) & 63));
            appendable.append(this.f.c((i6 >>> 6) & 63));
            appendable.append(this.f.c(i6 & 63));
            i2 -= 3;
        }
        if (i < i3) {
            g(appendable, bArr, i, i3 - i);
        }
    }

    @Override // defpackage.wn$d
    public wn h(wn$a wn_a, Character ch) {
        return new wn$c(wn_a, ch);
    }

    public wn$c(String str, String str2, Character ch) {
        this(new wn$a(str, str2.toCharArray()), ch);
    }
}
