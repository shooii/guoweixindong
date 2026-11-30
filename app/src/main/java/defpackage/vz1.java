package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class vz1 extends h0 {
    public final uz1 a;
    public final String b;

    public vz1(int i, String str) {
        uz1 uz1Var = new uz1();
        this.a = uz1Var;
        uz1Var.o(i);
        this.b = str;
    }

    public static /* synthetic */ vz1 i(CharSequence charSequence, int i) {
        return k(charSequence, i);
    }

    public static /* synthetic */ int j(CharSequence charSequence, int i) {
        return l(charSequence, i);
    }

    public static vz1 k(CharSequence charSequence, int i) {
        int iK = up3.k('#', charSequence, i, charSequence.length()) - i;
        if (iK == 0 || iK > 6) {
            return null;
        }
        int i2 = i + iK;
        if (i2 >= charSequence.length()) {
            return new vz1(iK, "");
        }
        char cCharAt = charSequence.charAt(i2);
        if (cCharAt != ' ' && cCharAt != '\t') {
            return null;
        }
        int iN = up3.n(charSequence, charSequence.length() - 1, i2);
        int iL = up3.l('#', charSequence, iN, i2);
        int iN2 = up3.n(charSequence, iL, i2);
        return iN2 != iL ? new vz1(iK, charSequence.subSequence(i2, iN2 + 1).toString()) : new vz1(iK, charSequence.subSequence(i2, iN + 1).toString());
    }

    public static int l(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != '-') {
            if (cCharAt != '=') {
                return 0;
            }
            if (m(charSequence, i + 1, '=')) {
                return 1;
            }
        }
        return m(charSequence, i + 1, '-') ? 2 : 0;
    }

    public static boolean m(CharSequence charSequence, int i, char c) {
        return up3.m(charSequence, up3.k(c, charSequence, i, charSequence.length()), charSequence.length()) >= charSequence.length();
    }

    @Override // defpackage.h0, defpackage.is
    public void b(g92 g92Var) {
        g92Var.a(this.b, this.a);
    }

    @Override // defpackage.is
    public cs e() {
        return this.a;
    }

    @Override // defpackage.is
    public es g(sp3 sp3Var) {
        return es.d();
    }
}
