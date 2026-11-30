package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class nl2 extends h0 {
    public final ml2 a;
    public boolean b;
    public int c;

    public nl2(ml2 ml2Var) {
        this.a = ml2Var;
    }

    public static /* synthetic */ nl2$b i(CharSequence charSequence, int i, int i2, boolean z) {
        return n(charSequence, i, i2, z);
    }

    public static /* synthetic */ boolean j(ml2 ml2Var, ml2 ml2Var2) {
        return m(ml2Var, ml2Var2);
    }

    public static boolean k(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static boolean l(CharSequence charSequence, int i) {
        char cCharAt;
        return i >= charSequence.length() || (cCharAt = charSequence.charAt(i)) == '\t' || cCharAt == ' ';
    }

    public static boolean m(ml2 ml2Var, ml2 ml2Var2) {
        if ((ml2Var instanceof cu) && (ml2Var2 instanceof cu)) {
            return k(Character.valueOf(((cu) ml2Var).p()), Character.valueOf(((cu) ml2Var2).p()));
        }
        if ((ml2Var instanceof ao3) && (ml2Var2 instanceof ao3)) {
            return k(Character.valueOf(((ao3) ml2Var).p()), Character.valueOf(((ao3) ml2Var2).p()));
        }
        return false;
    }

    public static nl2$b n(CharSequence charSequence, int i, int i2, boolean z) {
        boolean z2;
        nl2$c nl2_cO = o(charSequence, i);
        if (nl2_cO == null) {
            return null;
        }
        ml2 ml2Var = nl2_cO.a;
        int i3 = nl2_cO.b;
        int i4 = i2 + (i3 - i);
        int length = charSequence.length();
        int iA = i4;
        while (true) {
            if (i3 >= length) {
                z2 = false;
                break;
            }
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt != '\t') {
                if (cCharAt != ' ') {
                    z2 = true;
                    break;
                }
                iA++;
            } else {
                iA += up3.a(iA);
            }
            i3++;
        }
        if (z && (((ml2Var instanceof ao3) && ((ao3) ml2Var).q() != 1) || !z2)) {
            return null;
        }
        if (!z2 || iA - i4 > up3.a) {
            iA = i4 + 1;
        }
        return new nl2$b(ml2Var, iA);
    }

    public static nl2$c o(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt != '*' && cCharAt != '+' && cCharAt != '-') {
            return p(charSequence, i);
        }
        int i2 = i + 1;
        if (!l(charSequence, i2)) {
            return null;
        }
        cu cuVar = new cu();
        cuVar.q(cCharAt);
        return new nl2$c(cuVar, i2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x002e  */
    /* JADX WARN: Code duplicated, block: B:5:0x0009  */
    public static nl2$c p(CharSequence charSequence, int i) {
        int i2;
        int length = charSequence.length();
        int i3 = 0;
        for (int i4 = i; i4 < length; i4++) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt != ')' || cCharAt == '.') {
                if (i3 >= 1) {
                    i2 = i4 + 1;
                    if (l(charSequence, i2)) {
                        String string = charSequence.subSequence(i, i4).toString();
                        ao3 ao3Var = new ao3();
                        ao3Var.s(Integer.parseInt(string));
                        ao3Var.r(cCharAt);
                        return new nl2$c(ao3Var, i2);
                    }
                }
                return null;
            }
            switch (cCharAt) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    i3++;
                    if (i3 > 9) {
                        return null;
                    }
                    break;
                    break;
                default:
                    return null;
            }
            while (i4 < length) {
                char cCharAt2 = charSequence.charAt(i4);
                if (cCharAt2 != ')') {
                }
                if (i3 >= 1) {
                    i2 = i4 + 1;
                    if (l(charSequence, i2)) {
                        String string2 = charSequence.subSequence(i, i4).toString();
                        ao3 ao3Var2 = new ao3();
                        ao3Var2.s(Integer.parseInt(string2));
                        ao3Var2.r(cCharAt2);
                        return new nl2$c(ao3Var2, i2);
                    }
                }
                return null;
            }
        }
        return null;
    }

    @Override // defpackage.h0, defpackage.is
    public boolean a() {
        return true;
    }

    @Override // defpackage.h0, defpackage.is
    public boolean d(cs csVar) {
        if (!(csVar instanceof sl2)) {
            return false;
        }
        if (this.b && this.c == 1) {
            this.a.o(false);
            this.b = false;
        }
        return true;
    }

    @Override // defpackage.is
    public cs e() {
        return this.a;
    }

    @Override // defpackage.is
    public es g(sp3 sp3Var) {
        if (sp3Var.a()) {
            this.b = true;
            this.c = 0;
        } else if (this.b) {
            this.c++;
        }
        return es.b(sp3Var.getIndex());
    }
}
