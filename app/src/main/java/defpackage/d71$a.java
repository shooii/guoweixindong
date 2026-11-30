package defpackage;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import androidx.emoji2.text.c;
import androidx.emoji2.text.c$e;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d71$a extends c$e {
    public final Reference a;
    public final Reference b;

    public d71$a(TextView textView, d71 d71Var) {
        this.a = new WeakReference(textView);
        this.b = new WeakReference(d71Var);
    }

    @Override // androidx.emoji2.text.c$e
    public void b() {
        CharSequence text;
        CharSequence charSequenceO;
        super.b();
        TextView textView = (TextView) this.a.get();
        if (c(textView, (InputFilter) this.b.get()) && textView.isAttachedToWindow() && text != (charSequenceO = c.b().o((text = textView.getText())))) {
            int selectionStart = Selection.getSelectionStart(charSequenceO);
            int selectionEnd = Selection.getSelectionEnd(charSequenceO);
            textView.setText(charSequenceO);
            if (charSequenceO instanceof Spannable) {
                d71.b((Spannable) charSequenceO, selectionStart, selectionEnd);
            }
        }
    }

    public final boolean c(TextView textView, InputFilter inputFilter) {
        InputFilter[] filters;
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return false;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                return true;
            }
        }
        return false;
    }
}
