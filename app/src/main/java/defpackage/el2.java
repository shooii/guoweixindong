package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class el2 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public el2$b a = el2$b.START_DEFINITION;
    public final StringBuilder b = new StringBuilder();
    public final List c = new ArrayList();
    public boolean i = false;

    public final int a(CharSequence charSequence, int i) {
        int iM = up3.m(charSequence, i, charSequence.length());
        int iA = hl2.a(charSequence, iM);
        if (iA == -1) {
            return -1;
        }
        this.f = charSequence.charAt(iM) == '<' ? charSequence.subSequence(iM + 1, iA - 1).toString() : charSequence.subSequence(iM, iA).toString();
        int iM2 = up3.m(charSequence, iA, charSequence.length());
        if (iM2 >= charSequence.length()) {
            this.i = true;
            this.b.setLength(0);
        } else if (iM2 == iA) {
            return -1;
        }
        this.a = el2$b.START_TITLE;
        return iM2;
    }

    public final void b() {
        if (this.i) {
            String strE = h91.e(this.f);
            StringBuilder sb = this.h;
            this.c.add(new dl2(this.e, strE, sb != null ? h91.e(sb.toString()) : null));
            this.d = null;
            this.i = false;
            this.e = null;
            this.f = null;
            this.h = null;
        }
    }

    public List c() {
        b();
        return this.c;
    }

    public CharSequence d() {
        return this.b;
    }

    public final int e(CharSequence charSequence, int i) {
        int i2;
        int iC = hl2.c(charSequence, i);
        if (iC == -1) {
            return -1;
        }
        this.d.append(charSequence, i, iC);
        if (iC >= charSequence.length()) {
            this.d.append('\n');
            return iC;
        }
        if (charSequence.charAt(iC) != ']' || (i2 = iC + 1) >= charSequence.length() || charSequence.charAt(i2) != ':' || this.d.length() > 999) {
            return -1;
        }
        String strB = h91.b(this.d.toString());
        if (strB.isEmpty()) {
            return -1;
        }
        this.e = strB;
        this.a = el2$b.DESTINATION;
        return up3.m(charSequence, iC + 2, charSequence.length());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:? A[LOOP:0: B:6:0x0015->B:23:?, LOOP_END, SYNTHETIC] */
    public void f(CharSequence charSequence) {
        if (this.b.length() != 0) {
            this.b.append('\n');
        }
        this.b.append(charSequence);
        int iG = 0;
        while (iG < charSequence.length()) {
            switch (el2$a.a[this.a.ordinal()]) {
                case 1:
                    return;
                case 2:
                    iG = g(charSequence, iG);
                    if (iG == -1) {
                        this.a = el2$b.PARAGRAPH;
                        return;
                    }
                    break;
                case 3:
                    iG = e(charSequence, iG);
                    if (iG == -1) {
                        this.a = el2$b.PARAGRAPH;
                        return;
                    }
                    break;
                case 4:
                    iG = a(charSequence, iG);
                    if (iG == -1) {
                        this.a = el2$b.PARAGRAPH;
                        return;
                    }
                    break;
                case 5:
                    iG = h(charSequence, iG);
                    if (iG == -1) {
                        this.a = el2$b.PARAGRAPH;
                        return;
                    }
                    break;
                case 6:
                    iG = i(charSequence, iG);
                    if (iG == -1) {
                        this.a = el2$b.PARAGRAPH;
                        return;
                    }
                    break;
                default:
                    if (iG == -1) {
                        this.a = el2$b.PARAGRAPH;
                        return;
                    }
                    break;
            }
        }
    }

    public final int g(CharSequence charSequence, int i) {
        int iM = up3.m(charSequence, i, charSequence.length());
        if (iM >= charSequence.length() || charSequence.charAt(iM) != '[') {
            return -1;
        }
        this.a = el2$b.LABEL;
        this.d = new StringBuilder();
        int i2 = iM + 1;
        if (i2 >= charSequence.length()) {
            this.d.append('\n');
        }
        return i2;
    }

    public final int h(CharSequence charSequence, int i) {
        int iM = up3.m(charSequence, i, charSequence.length());
        if (iM >= charSequence.length()) {
            this.a = el2$b.START_DEFINITION;
            return iM;
        }
        this.g = (char) 0;
        char cCharAt = charSequence.charAt(iM);
        if (cCharAt == '\"' || cCharAt == '\'') {
            this.g = cCharAt;
        } else if (cCharAt == '(') {
            this.g = ')';
        }
        if (this.g == 0) {
            b();
            this.a = el2$b.START_DEFINITION;
            return iM;
        }
        this.a = el2$b.TITLE;
        this.h = new StringBuilder();
        int i2 = iM + 1;
        if (i2 == charSequence.length()) {
            this.h.append('\n');
        }
        return i2;
    }

    public final int i(CharSequence charSequence, int i) {
        int iE = hl2.e(charSequence, i, this.g);
        if (iE == -1) {
            return -1;
        }
        this.h.append(charSequence.subSequence(i, iE));
        if (iE >= charSequence.length()) {
            this.h.append('\n');
            return iE;
        }
        int iM = up3.m(charSequence, iE + 1, charSequence.length());
        if (iM != charSequence.length()) {
            return -1;
        }
        this.i = true;
        b();
        this.b.setLength(0);
        this.a = el2$b.START_DEFINITION;
        return iM;
    }
}
