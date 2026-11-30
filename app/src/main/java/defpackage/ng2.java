package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ng2 extends kg2 {
    public ng2(ig2$a ig2_a) {
        super(ig2_a);
    }

    @Override // defpackage.kg2, defpackage.ig2
    public void S1(String str) {
        if (str == null) {
            X1();
            return;
        }
        long j = this.a.k;
        int i = 0;
        boolean z = (ig2$b.EscapeNoneAscii.mask & j) != 0;
        boolean z2 = (j & ig2$b.BrowserSecure.mask) != 0;
        char c = this.g;
        int length = str.length();
        int i2 = this.k + length + 2;
        if (i2 >= this.t.length) {
            e2(i2);
        }
        int iApplyAsInt = md2.y.applyAsInt(str);
        byte[] bArr = (byte[]) md2.z.apply(str);
        int i3 = this.k;
        char[] cArr = this.t;
        int i4 = i3 + 1;
        cArr[i3] = c;
        while (i < length) {
            char c2 = iApplyAsInt == 0 ? bArr[i] : md2.a.getChar(str, ((long) Unsafe.ARRAY_CHAR_BASE_OFFSET) + ((long) (i * 2)));
            if (c2 == '\\' || c2 == c || c2 < ' ' || ((z2 && (c2 == '<' || c2 == '>' || c2 == '(' || c2 == ')')) || (z && c2 > 127))) {
                f2(str);
                return;
            } else {
                cArr[i4] = c2;
                i++;
                i4++;
            }
        }
        cArr[i4] = c;
        this.k = i4 + 1;
    }
}
