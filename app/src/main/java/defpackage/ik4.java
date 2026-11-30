package defpackage;

import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ik4 {
    public static void a(TextView textView, String str, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ik4$b ik4_b = (ik4$b) it.next();
            int iLastIndexOf = str.lastIndexOf(ik4_b.a);
            if (iLastIndexOf != -1) {
                int length = ik4_b.a.length() + iLastIndexOf;
                spannableStringBuilder.setSpan(new ik4$a(ik4_b), iLastIndexOf, length, 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(ik4_b.b), iLastIndexOf, length, 33);
            }
        }
        textView.setText(spannableStringBuilder);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
    }
}
