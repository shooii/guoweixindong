package androidx.emoji2.text;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.MetaKeyKeyListener;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import defpackage.f71;
import defpackage.g65;
import defpackage.g71;
import defpackage.gk4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d {
    public final c$i a;
    public final f b;
    public c$d c;
    public final boolean d;
    public final int[] e;

    public d(f fVar, c$i c_i, c$d c_d, boolean z, int[] iArr) {
        this.a = c_i;
        this.b = fVar;
        this.c = c_d;
        this.d = z;
        this.e = iArr;
    }

    public static boolean b(Editable editable, KeyEvent keyEvent, boolean z) {
        g71[] g71VarArr;
        if (g(keyEvent)) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (!f(selectionStart, selectionEnd) && (g71VarArr = (g71[]) editable.getSpans(selectionStart, selectionEnd, g71.class)) != null && g71VarArr.length > 0) {
            for (g71 g71Var : g71VarArr) {
                int spanStart = editable.getSpanStart(g71Var);
                int spanEnd = editable.getSpanEnd(g71Var);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean c(InputConnection inputConnection, Editable editable, int i, int i2, boolean z) {
        int iMax;
        int iMin;
        if (editable != null && inputConnection != null && i >= 0 && i2 >= 0) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (f(selectionStart, selectionEnd)) {
                return false;
            }
            if (z) {
                iMax = d$a.a(editable, selectionStart, Math.max(i, 0));
                iMin = d$a.b(editable, selectionEnd, Math.max(i2, 0));
                if (iMax == -1 || iMin == -1) {
                    return false;
                }
            } else {
                iMax = Math.max(selectionStart - i, 0);
                iMin = Math.min(selectionEnd + i2, editable.length());
            }
            g71[] g71VarArr = (g71[]) editable.getSpans(iMax, iMin, g71.class);
            if (g71VarArr != null && g71VarArr.length > 0) {
                for (g71 g71Var : g71VarArr) {
                    int spanStart = editable.getSpanStart(g71Var);
                    int spanEnd = editable.getSpanEnd(g71Var);
                    iMax = Math.min(spanStart, iMax);
                    iMin = Math.max(spanEnd, iMin);
                }
                int iMax2 = Math.max(iMax, 0);
                int iMin2 = Math.min(iMin, editable.length());
                inputConnection.beginBatchEdit();
                editable.delete(iMax2, iMin2);
                inputConnection.endBatchEdit();
                return true;
            }
        }
        return false;
    }

    public static boolean d(Editable editable, int i, KeyEvent keyEvent) {
        boolean zB;
        if (i != 67) {
            zB = i != 112 ? false : b(editable, keyEvent, true);
        } else {
            zB = b(editable, keyEvent, false);
        }
        if (!zB) {
            return false;
        }
        MetaKeyKeyListener.adjustMetaAfterKeypress(editable);
        return true;
    }

    public static boolean f(int i, int i2) {
        return i == -1 || i2 == -1 || i != i2;
    }

    public static boolean g(KeyEvent keyEvent) {
        return !KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState());
    }

    public final void a(Spannable spannable, f71 f71Var, int i, int i2) {
        spannable.setSpan(this.a.a(f71Var), i, i2, 33);
    }

    public final boolean e(CharSequence charSequence, int i, int i2, f71 f71Var) {
        if (f71Var.d() == 0) {
            f71Var.k(this.c.a(charSequence, i, i2, f71Var.h()));
        }
        return f71Var.d() == 2;
    }

    public CharSequence h(CharSequence charSequence, int i, int i2, int i3, boolean z) {
        g65 g65Var;
        gk4 gk4Var;
        int iCharCount;
        g71[] g71VarArr;
        boolean z2 = charSequence instanceof gk4;
        if (z2) {
            ((gk4) charSequence).a();
        }
        if (!z2) {
            try {
                g65Var = charSequence instanceof Spannable ? new g65((Spannable) charSequence) : (!(charSequence instanceof Spanned) || ((Spanned) charSequence).nextSpanTransition(i + (-1), i2 + 1, g71.class) > i2) ? null : new g65(charSequence);
            } catch (Throwable th) {
                if (z2) {
                    ((gk4) charSequence).d();
                }
                throw th;
            }
        }
        if (g65Var != null && (g71VarArr = (g71[]) g65Var.getSpans(i, i2, g71.class)) != null && g71VarArr.length > 0) {
            for (g71 g71Var : g71VarArr) {
                int spanStart = g65Var.getSpanStart(g71Var);
                int spanEnd = g65Var.getSpanEnd(g71Var);
                if (spanStart != i2) {
                    g65Var.removeSpan(g71Var);
                }
                i = Math.min(spanStart, i);
                i2 = Math.max(spanEnd, i2);
            }
        }
        if (i != i2 && i < charSequence.length()) {
            if (i3 != Integer.MAX_VALUE && g65Var != null) {
                i3 -= ((g71[]) g65Var.getSpans(0, g65Var.length(), g71.class)).length;
            }
            d$b d_b = new d$b(this.b.f(), this.d, this.e);
            int iCodePointAt = Character.codePointAt(charSequence, i);
            int i4 = 0;
            g65 g65Var2 = g65Var;
            loop1: while (true) {
                iCharCount = i;
                while (true) {
                    if (i >= i2 || i4 >= i3) {
                        break loop1;
                    }
                    int iA = d_b.a(iCodePointAt);
                    if (iA == 1) {
                        iCharCount += Character.charCount(Character.codePointAt(charSequence, iCharCount));
                        if (iCharCount < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        }
                        i = iCharCount;
                    } else if (iA == 2) {
                        i += Character.charCount(iCodePointAt);
                        if (i < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, i);
                        }
                    } else if (iA != 3) {
                    }
                }
                if (z || !e(charSequence, iCharCount, i, d_b.c())) {
                    if (g65Var2 == null) {
                        g65Var2 = new g65((Spannable) new SpannableString(charSequence));
                    }
                    a(g65Var2, d_b.c(), iCharCount, i);
                    i4++;
                }
            }
            if (d_b.e() && i4 < i3 && (z || !e(charSequence, iCharCount, i, d_b.b()))) {
                if (g65Var2 == null) {
                    g65Var2 = new g65(charSequence);
                }
                a(g65Var2, d_b.b(), iCharCount, i);
            }
            if (g65Var2 == null) {
                if (z2) {
                    gk4Var = (gk4) charSequence;
                }
                return charSequence;
            }
            Spannable spannableB = g65Var2.b();
            if (z2) {
                ((gk4) charSequence).d();
            }
            return spannableB;
        }
        if (!z2) {
            return charSequence;
        }
        gk4Var = (gk4) charSequence;
        gk4Var.d();
        return charSequence;
    }
}
