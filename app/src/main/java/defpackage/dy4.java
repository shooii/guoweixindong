package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint$FontMetricsInt;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.view.ActionMode$Callback;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class dy4 {
    public static Drawable[] a(TextView textView) {
        return textView.getCompoundDrawablesRelative();
    }

    public static int b(TextView textView) {
        return textView.getPaddingTop() - textView.getPaint().getFontMetricsInt().top;
    }

    public static int c(TextView textView) {
        return textView.getPaddingBottom() + textView.getPaint().getFontMetricsInt().bottom;
    }

    public static int d(TextView textView) {
        return textView.getMaxLines();
    }

    public static int e(TextDirectionHeuristic textDirectionHeuristic) {
        TextDirectionHeuristic textDirectionHeuristic2;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        if (textDirectionHeuristic == textDirectionHeuristic3 || textDirectionHeuristic == (textDirectionHeuristic2 = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            return 1;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.ANYRTL_LTR) {
            return 2;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LTR) {
            return 3;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.RTL) {
            return 4;
        }
        if (textDirectionHeuristic == TextDirectionHeuristics.LOCALE) {
            return 5;
        }
        if (textDirectionHeuristic == textDirectionHeuristic2) {
            return 6;
        }
        return textDirectionHeuristic == textDirectionHeuristic3 ? 7 : 1;
    }

    public static aw3$a f(TextView textView) {
        return new aw3$a(dy4$b.c(textView));
    }

    public static void g(TextView textView, ColorStateList colorStateList) {
        hw3.g(textView);
        dy4$a.f(textView, colorStateList);
    }

    public static void h(TextView textView, PorterDuff$Mode porterDuff$Mode) {
        hw3.g(textView);
        dy4$a.g(textView, porterDuff$Mode);
    }

    public static void i(TextView textView, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        textView.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    public static void j(TextView textView, int i) {
        hw3.d(i);
        dy4$b.d(textView, i);
    }

    public static void k(TextView textView, int i) {
        hw3.d(i);
        Paint$FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static void l(TextView textView, int i) {
        hw3.d(i);
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public static void m(TextView textView, aw3 aw3Var) {
        throw null;
    }

    public static void n(TextView textView, int i) {
        textView.setTextAppearance(i);
    }

    public static void o(TextView textView, aw3$a aw3_a) {
        textView.setTextDirection(e(aw3_a.d()));
        textView.getPaint().set(aw3_a.e());
        dy4$a.e(textView, aw3_a.b());
        dy4$a.h(textView, aw3_a.c());
    }

    public static ActionMode$Callback p(ActionMode$Callback actionMode$Callback) {
        return actionMode$Callback;
    }

    public static ActionMode$Callback q(TextView textView, ActionMode$Callback actionMode$Callback) {
        return actionMode$Callback;
    }
}
