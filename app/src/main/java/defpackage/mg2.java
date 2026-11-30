package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mg2 extends kg2 {
    public mg2(ig2$a ig2_a) {
        super(ig2_a);
    }

    @Override // defpackage.kg2, defpackage.ig2
    public void S1(String str) {
        if (str == null) {
            X1();
            return;
        }
        long j = this.a.k;
        boolean z = (ig2$b.BrowserSecure.mask & j) != 0;
        boolean z2 = (j & ig2$b.EscapeNoneAscii.mask) != 0;
        char[] cArr = (char[]) md2.a.getObject(str, md2.g);
        int length = cArr.length;
        for (char c : cArr) {
            if (c == this.g || c == '\\' || c < ' ' || ((z && (c == '<' || c == '>' || c == '(' || c == ')')) || (z2 && c > 127))) {
                f2(str);
                return;
            }
        }
        int i = this.k;
        int i2 = i + length + 2;
        if (i2 >= this.t.length) {
            e2(i2);
        }
        char[] cArr2 = this.t;
        int i3 = i + 1;
        cArr2[i] = this.g;
        System.arraycopy(cArr, 0, cArr2, i3, cArr.length);
        int i4 = i3 + length;
        cArr2[i4] = this.g;
        this.k = i4 + 1;
    }
}
