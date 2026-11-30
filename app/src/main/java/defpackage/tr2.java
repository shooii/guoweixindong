package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import android.widget.TextView$BufferType;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class tr2 extends qr2 {
    public final TextView$BufferType a;
    public final qp3 b;
    public final zr2 c;
    public final sr2 d;
    public final List e;
    public final boolean f;

    public tr2(TextView$BufferType textView$BufferType, qr2$b qr2_b, qp3 qp3Var, zr2 zr2Var, sr2 sr2Var, List list, boolean z) {
        this.a = textView$BufferType;
        this.b = qp3Var;
        this.c = zr2Var;
        this.d = sr2Var;
        this.e = list;
        this.f = z;
    }

    @Override // defpackage.qr2
    public void b(TextView textView, String str) {
        e(textView, f(str));
    }

    public b53 c(String str) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            str = ((ur2) it.next()).f(str);
        }
        return this.b.b(str);
    }

    public Spanned d(b53 b53Var) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((ur2) it.next()).g(b53Var);
        }
        yr2 yr2VarA = this.c.a();
        b53Var.a(yr2VarA);
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            ((ur2) it2.next()).c(b53Var, yr2VarA);
        }
        return yr2VarA.builder().l();
    }

    public void e(TextView textView, Spanned spanned) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((ur2) it.next()).j(textView, spanned);
        }
        textView.setText(spanned, this.a);
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            ((ur2) it2.next()).d(textView);
        }
    }

    public Spanned f(String str) {
        Spanned spannedD = d(c(str));
        return (TextUtils.isEmpty(spannedD) && this.f && !TextUtils.isEmpty(str)) ? new SpannableStringBuilder(str) : spannedD;
    }
}
