package defpackage;

import com.umeng.analytics.pro.bc;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class wn$b extends wn$d {
    public final char[] i;

    public wn$b(wn$a wn_a) {
        super(wn_a, null);
        this.i = new char[512];
        fw3.d(wn$a.a(wn_a).length == 16);
        for (int i = 0; i < 256; i++) {
            this.i[i] = wn_a.c(i >>> 4);
            this.i[i | bc.e] = wn_a.c(i & 15);
        }
    }

    @Override // defpackage.wn$d, defpackage.wn
    public void d(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        fw3.n(appendable);
        fw3.r(i, i + i2, bArr.length);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i + i3] & 255;
            appendable.append(this.i[i4]);
            appendable.append(this.i[i4 | bc.e]);
        }
    }

    @Override // defpackage.wn$d
    public wn h(wn$a wn_a, Character ch) {
        return new wn$b(wn_a);
    }

    public wn$b(String str, String str2) {
        this(new wn$a(str, str2.toCharArray()));
    }
}
