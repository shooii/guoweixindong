package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ni1 extends h0 {
    public final mi1 a;
    public String b;
    public StringBuilder c;

    public ni1(char c, int i, int i2) {
        mi1 mi1Var = new mi1();
        this.a = mi1Var;
        this.c = new StringBuilder();
        mi1Var.s(c);
        mi1Var.u(i);
        mi1Var.t(i2);
    }

    public static /* synthetic */ ni1 i(CharSequence charSequence, int i, int i2) {
        return k(charSequence, i, i2);
    }

    public static /* synthetic */ mi1 j(ni1 ni1Var) {
        return ni1Var.a;
    }

    public static ni1 k(CharSequence charSequence, int i, int i2) {
        int length = charSequence.length();
        int i3 = 0;
        int i4 = 0;
        for (int i5 = i; i5 < length; i5++) {
            char cCharAt = charSequence.charAt(i5);
            if (cCharAt == '`') {
                i3++;
            } else {
                if (cCharAt != '~') {
                    break;
                }
                i4++;
            }
        }
        if (i3 >= 3 && i4 == 0) {
            if (up3.b('`', charSequence, i + i3) != -1) {
                return null;
            }
            return new ni1('`', i3, i2);
        }
        if (i4 < 3 || i3 != 0) {
            return null;
        }
        return new ni1('~', i4, i2);
    }

    @Override // defpackage.is
    public cs e() {
        return this.a;
    }

    @Override // defpackage.h0, defpackage.is
    public void f(CharSequence charSequence) {
        if (this.b == null) {
            this.b = charSequence.toString();
        } else {
            this.c.append(charSequence);
            this.c.append('\n');
        }
    }

    @Override // defpackage.is
    public es g(sp3 sp3Var) {
        int iE = sp3Var.e();
        int index = sp3Var.getIndex();
        CharSequence charSequenceB = sp3Var.b();
        if (sp3Var.d() < up3.a && l(charSequenceB, iE)) {
            return es.c();
        }
        int length = charSequenceB.length();
        for (int iO = this.a.o(); iO > 0 && index < length && charSequenceB.charAt(index) == ' '; iO--) {
            index++;
        }
        return es.b(index);
    }

    @Override // defpackage.h0, defpackage.is
    public void h() {
        this.a.v(h91.e(this.b.trim()));
        this.a.w(this.c.toString());
    }

    public final boolean l(CharSequence charSequence, int i) {
        char cN = this.a.n();
        int iP = this.a.p();
        int iK = up3.k(cN, charSequence, i, charSequence.length()) - i;
        return iK >= iP && up3.m(charSequence, i + iK, charSequence.length()) == charSequence.length();
    }
}
