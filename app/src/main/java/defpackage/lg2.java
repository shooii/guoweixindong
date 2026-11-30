package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lg2 extends kg2 {
    public lg2(ig2$a ig2_a) {
        super(ig2_a);
    }

    @Override // defpackage.kg2, defpackage.ig2
    public void S1(String str) {
        if (str == null) {
            if (a0(ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask)) {
                S1("");
                return;
            } else {
                G1();
                return;
            }
        }
        long j = this.a.k;
        boolean z = (ig2$b.BrowserSecure.mask & j) != 0;
        boolean z2 = (j & ig2$b.EscapeNoneAscii.mask) != 0;
        char[] cArrB = md2.b(str);
        int length = cArrB.length;
        for (char c : cArrB) {
            if (c == this.g || c == '\\' || c < ' ' || ((z && (c == '<' || c == '>' || c == '(' || c == ')')) || (z2 && c > 127))) {
                f2(str);
                return;
            }
        }
        int i = this.k + length + 2;
        if (i >= this.t.length) {
            e2(i);
        }
        char[] cArr = this.t;
        int i2 = this.k;
        int i3 = i2 + 1;
        this.k = i3;
        cArr[i2] = this.g;
        System.arraycopy(cArrB, 0, cArr, i3, cArrB.length);
        int i4 = this.k + length;
        char[] cArr2 = this.t;
        this.k = i4 + 1;
        cArr2[i4] = this.g;
    }
}
