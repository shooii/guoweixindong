package defpackage;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class n45 {
    public static void a(Spannable spannable, int i, int i2, o45 o45Var, k45 k45Var, Map map, int i3) {
        k45 k45VarE;
        o45 o45VarF;
        int i4;
        if (o45Var.n() != -1) {
            spannable.setSpan(new StyleSpan(o45Var.n()), i, i2, 33);
        }
        if (o45Var.u()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (o45Var.v()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (o45Var.s()) {
            fk4.b(spannable, new ForegroundColorSpan(o45Var.d()), i, i2, 33);
        }
        if (o45Var.r()) {
            fk4.b(spannable, new BackgroundColorSpan(o45Var.b()), i, i2, 33);
        }
        if (o45Var.e() != null) {
            fk4.b(spannable, new TypefaceSpan(o45Var.e()), i, i2, 33);
        }
        if (o45Var.q() != null) {
            kx4 kx4Var = (kx4) fw3.n(o45Var.q());
            int i5 = kx4Var.a;
            if (i5 == -1) {
                i5 = (i3 == 2 || i3 == 1) ? 3 : 1;
                i4 = 1;
            } else {
                i4 = kx4Var.b;
            }
            int i6 = kx4Var.c;
            if (i6 == -2) {
                i6 = 1;
            }
            fk4.b(spannable, new lx4(i5, i4, i6), i, i2, 33);
        }
        int iL = o45Var.l();
        if (iL == 2) {
            k45 k45VarD = d(k45Var, map);
            if (k45VarD != null && (k45VarE = e(k45VarD, map)) != null) {
                if (k45VarE.g() != 1 || k45VarE.f(0).b == null) {
                    nn2.f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) f85.h(k45VarE.f(0).b);
                    o45 o45VarF2 = f(k45VarE.f, k45VarE.l(), map);
                    int iK = o45VarF2 != null ? o45VarF2.k() : -1;
                    if (iK == -1 && (o45VarF = f(k45VarD.f, k45VarD.l(), map)) != null) {
                        iK = o45VarF.k();
                    }
                    spannable.setSpan(new i94(str, iK), i, i2, 33);
                }
            }
        } else if (iL == 3 || iL == 4) {
            spannable.setSpan(new gx0(), i, i2, 33);
        }
        if (o45Var.p()) {
            fk4.b(spannable, new w32(), i, i2, 33);
        }
        int iG = o45Var.g();
        if (iG == 1) {
            fk4.b(spannable, new AbsoluteSizeSpan((int) o45Var.f(), true), i, i2, 33);
        } else if (iG == 2) {
            fk4.b(spannable, new RelativeSizeSpan(o45Var.f()), i, i2, 33);
        } else {
            if (iG != 3) {
                return;
            }
            fk4.a(spannable, o45Var.f() / 100.0f, i, i2, 33);
        }
    }

    public static String b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    public static void c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    public static k45 d(k45 k45Var, Map map) {
        while (k45Var != null) {
            o45 o45VarF = f(k45Var.f, k45Var.l(), map);
            if (o45VarF != null && o45VarF.l() == 1) {
                return k45Var;
            }
            k45Var = k45Var.j;
        }
        return null;
    }

    public static k45 e(k45 k45Var, Map map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(k45Var);
        while (!arrayDeque.isEmpty()) {
            k45 k45Var2 = (k45) arrayDeque.pop();
            o45 o45VarF = f(k45Var2.f, k45Var2.l(), map);
            if (o45VarF != null && o45VarF.l() == 3) {
                return k45Var2;
            }
            for (int iG = k45Var2.g() - 1; iG >= 0; iG--) {
                arrayDeque.push(k45Var2.f(iG));
            }
        }
        return null;
    }

    public static o45 f(o45 o45Var, String[] strArr, Map map) {
        int i = 0;
        if (o45Var == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (o45) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                o45 o45Var2 = new o45();
                int length = strArr.length;
                while (i < length) {
                    o45Var2.a((o45) map.get(strArr[i]));
                    i++;
                }
                return o45Var2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return o45Var.a((o45) map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i < length2) {
                    o45Var.a((o45) map.get(strArr[i]));
                    i++;
                }
            }
        }
        return o45Var;
    }
}
