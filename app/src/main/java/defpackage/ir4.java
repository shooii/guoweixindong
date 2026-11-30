package defpackage;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ir4 {
    public static /* synthetic */ boolean a(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    public static /* synthetic */ boolean b(Object obj) {
        return !(obj instanceof zi2);
    }

    public static void c(vl0$b vl0_b) {
        vl0_b.b();
        if (vl0_b.e() instanceof Spanned) {
            if (!(vl0_b.e() instanceof Spannable)) {
                vl0_b.o(SpannableString.valueOf(vl0_b.e()));
            }
            e((Spannable) fw3.n(vl0_b.e()), new gr4());
        }
        d(vl0_b);
    }

    public static void d(vl0$b vl0_b) {
        vl0_b.q(-3.4028235E38f, Integer.MIN_VALUE);
        if (vl0_b.e() instanceof Spanned) {
            if (!(vl0_b.e() instanceof Spannable)) {
                vl0_b.o(SpannableString.valueOf(vl0_b.e()));
            }
            e((Spannable) fw3.n(vl0_b.e()), new hr4());
        }
    }

    public static void e(Spannable spannable, jw3 jw3Var) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (jw3Var.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    public static float f(int i, float f, int i2, int i3) {
        float f2;
        if (f == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i == 0) {
            f2 = i3;
        } else {
            if (i != 1) {
                if (i != 2) {
                    return -3.4028235E38f;
                }
                return f;
            }
            f2 = i2;
        }
        return f * f2;
    }
}
