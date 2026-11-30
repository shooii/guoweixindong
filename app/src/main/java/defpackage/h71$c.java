package defpackage;

import android.text.InputFilter;
import android.widget.TextView;
import androidx.emoji2.text.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h71$c extends h71$b {
    public final h71$a a;

    public h71$c(TextView textView) {
        this.a = new h71$a(textView);
    }

    @Override // defpackage.h71$b
    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return d() ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // defpackage.h71$b
    public void b(boolean z) {
        if (d()) {
            return;
        }
        this.a.b(z);
    }

    @Override // defpackage.h71$b
    public void c(boolean z) {
        boolean zD = d();
        h71$a h71_a = this.a;
        if (zD) {
            h71_a.g(z);
        } else {
            h71_a.c(z);
        }
    }

    public final boolean d() {
        return !c.h();
    }
}
