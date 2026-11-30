package defpackage;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.emoji2.text.c;
import androidx.emoji2.text.c$e;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i71 implements TextWatcher {
    public final EditText a;
    public final boolean b;
    public c$e c;
    public int d = Integer.MAX_VALUE;
    public int e = 0;
    public boolean f = true;

    public i71(EditText editText, boolean z) {
        this.a = editText;
        this.b = z;
    }

    public static void b(EditText editText, int i) {
        if (i == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            c.b().o(editableText);
            d71.b(editableText, selectionStart, selectionEnd);
        }
    }

    public final c$e a() {
        c$e c_e = this.c;
        if (c_e != null) {
            return c_e;
        }
        i71$a i71_a = new i71$a(this.a);
        this.c = i71_a;
        return i71_a;
    }

    public void c(boolean z) {
        if (this.f != z) {
            if (this.c != null) {
                c.b().t(this.c);
            }
            this.f = z;
            if (z) {
                b(this.a, c.b().d());
            }
        }
    }

    public final boolean d() {
        if (this.f) {
            return (this.b || c.h()) ? false : true;
        }
        return true;
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (this.a.isInEditMode() || d() || i2 > i3 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iD = c.b().d();
        if (iD != 0) {
            if (iD == 1) {
                c.b().r((Spannable) charSequence, i, i + i3, this.d, this.e);
                return;
            } else if (iD != 3) {
                return;
            }
        }
        c.b().s(a());
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
