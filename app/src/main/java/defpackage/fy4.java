package defpackage;

import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class fy4 {
    public final WeakReference a;

    public fy4(TextView textView) {
        this.a = new WeakReference(textView);
    }

    public static void a(Spannable spannable, TextView textView) {
        fy4[] fy4VarArr = (fy4[]) spannable.getSpans(0, spannable.length(), fy4.class);
        if (fy4VarArr != null) {
            for (fy4 fy4Var : fy4VarArr) {
                spannable.removeSpan(fy4Var);
            }
        }
        spannable.setSpan(new fy4(textView), 0, spannable.length(), 18);
    }
}
