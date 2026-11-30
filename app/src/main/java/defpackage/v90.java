package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class v90 implements jw3 {
    public static /* synthetic */ String a(char c) {
        return s(c);
    }

    public static v90 c() {
        return v90$b.b;
    }

    public static v90 d(CharSequence charSequence) {
        int length = charSequence.length();
        if (length == 0) {
            return q();
        }
        if (length != 1) {
            return length != 2 ? new v90$c(charSequence) : j(charSequence.charAt(0), charSequence.charAt(1));
        }
        return i(charSequence.charAt(0));
    }

    public static v90 f() {
        return v90$d.b;
    }

    public static v90 i(char c) {
        return new v90$f(c);
    }

    public static v90$g j(char c, char c2) {
        return new v90$g(c, c2);
    }

    public static v90 k(char c) {
        return new v90$h(c);
    }

    public static v90 l() {
        return v90$i.b;
    }

    public static v90 q() {
        return v90$m.b;
    }

    public static v90 r(CharSequence charSequence) {
        return d(charSequence).p();
    }

    public static String s(char c) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public v90 b(v90 v90Var) {
        return new v90$a(this, v90Var);
    }

    public boolean e(Character ch) {
        return m(ch.charValue());
    }

    public int g(CharSequence charSequence) {
        return h(charSequence, 0);
    }

    public int h(CharSequence charSequence, int i) {
        int length = charSequence.length();
        fw3.p(i, length);
        while (i < length) {
            if (m(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public abstract boolean m(char c);

    public boolean n(CharSequence charSequence) {
        for (int length = charSequence.length() - 1; length >= 0; length--) {
            if (!m(charSequence.charAt(length))) {
                return false;
            }
        }
        return true;
    }

    public boolean o(CharSequence charSequence) {
        return g(charSequence) == -1;
    }

    public v90 p() {
        return new v90$k(this);
    }
}
