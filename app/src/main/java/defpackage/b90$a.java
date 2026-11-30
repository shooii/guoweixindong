package defpackage;

import android.text.Layout$Alignment;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b90$a {
    public final List a = new ArrayList();
    public final List b = new ArrayList();
    public final StringBuilder c = new StringBuilder();
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public b90$a(int i, int i2) {
        j(i);
        this.h = i2;
    }

    public static /* synthetic */ int a(b90$a b90_a, int i) {
        b90_a.f = i;
        return i;
    }

    public static /* synthetic */ int b(b90$a b90_a) {
        return b90_a.d;
    }

    public static /* synthetic */ int c(b90$a b90_a, int i) {
        b90_a.d = i;
        return i;
    }

    public static /* synthetic */ int d(b90$a b90_a, int i) {
        b90_a.e = i;
        return i;
    }

    public static void n(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
        if (i3 == -1) {
            return;
        }
        spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
    }

    public static void o(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
    }

    public static void q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
        spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
    }

    public void e(char c) {
        if (this.c.length() < 32) {
            this.c.append(c);
        }
    }

    public void f() {
        int length = this.c.length();
        if (length > 0) {
            this.c.delete(length - 1, length);
            for (int size = this.a.size() - 1; size >= 0; size--) {
                b90$a$a b90_a_a = (b90$a$a) this.a.get(size);
                int i = b90_a_a.c;
                if (i != length) {
                    return;
                }
                b90_a_a.c = i - 1;
            }
        }
    }

    public vl0 g(int i) {
        float f;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        for (int i2 = 0; i2 < this.b.size(); i2++) {
            spannableStringBuilder.append((CharSequence) this.b.get(i2));
            spannableStringBuilder.append('\n');
        }
        spannableStringBuilder.append((CharSequence) h());
        if (spannableStringBuilder.length() == 0) {
            return null;
        }
        int i3 = this.e + this.f;
        int length = (32 - i3) - spannableStringBuilder.length();
        int i4 = i3 - length;
        if (i == Integer.MIN_VALUE) {
            i = (this.g != 2 || (Math.abs(i4) >= 3 && length >= 0)) ? (this.g != 2 || i4 <= 0) ? 0 : 2 : 1;
        }
        if (i != 1) {
            if (i == 2) {
                i3 = 32 - length;
            }
            f = ((i3 / 32.0f) * 0.8f) + 0.1f;
        } else {
            f = 0.5f;
        }
        int i5 = this.d;
        if (i5 > 7) {
            i5 -= 17;
        } else if (this.g == 1) {
            i5 -= this.h - 1;
        }
        return new vl0$b().o(spannableStringBuilder).p(Layout$Alignment.ALIGN_NORMAL).h(i5, 1).k(f).l(i).a();
    }

    public final SpannableString h() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
        int length = spannableStringBuilder.length();
        int i = -1;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = 0;
        int i6 = 0;
        boolean z = false;
        while (i5 < this.a.size()) {
            b90$a$a b90_a_a = (b90$a$a) this.a.get(i5);
            boolean z2 = b90_a_a.b;
            int i7 = b90_a_a.a;
            if (i7 != 8) {
                boolean z3 = i7 == 7;
                if (i7 != 7) {
                    i4 = b90.q()[i7];
                }
                z = z3;
            }
            int i8 = b90_a_a.c;
            i5++;
            if (i8 != (i5 < this.a.size() ? ((b90$a$a) this.a.get(i5)).c : length)) {
                if (i != -1 && !z2) {
                    q(spannableStringBuilder, i, i8);
                    i = -1;
                } else if (i == -1 && z2) {
                    i = i8;
                }
                if (i2 != -1 && !z) {
                    o(spannableStringBuilder, i2, i8);
                    i2 = -1;
                } else if (i2 == -1 && z) {
                    i2 = i8;
                }
                if (i4 != i3) {
                    n(spannableStringBuilder, i6, i8, i3);
                    i3 = i4;
                    i6 = i8;
                }
            }
        }
        if (i != -1 && i != length) {
            q(spannableStringBuilder, i, length);
        }
        if (i2 != -1 && i2 != length) {
            o(spannableStringBuilder, i2, length);
        }
        if (i6 != length) {
            n(spannableStringBuilder, i6, length, i3);
        }
        return new SpannableString(spannableStringBuilder);
    }

    public boolean i() {
        return this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0;
    }

    public void j(int i) {
        this.g = i;
        this.a.clear();
        this.b.clear();
        this.c.setLength(0);
        this.d = 15;
        this.e = 0;
        this.f = 0;
    }

    public void k() {
        this.b.add(h());
        this.c.setLength(0);
        this.a.clear();
        int iMin = Math.min(this.h, this.d);
        while (this.b.size() >= iMin) {
            this.b.remove(0);
        }
    }

    public void l(int i) {
        this.g = i;
    }

    public void m(int i) {
        this.h = i;
    }

    public void p(int i, boolean z) {
        this.a.add(new b90$a$a(i, z, this.c.length()));
    }
}
