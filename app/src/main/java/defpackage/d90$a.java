package defpackage;

import android.text.Layout$Alignment;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d90$a {
    public static final Comparator c = new c90();
    public final vl0 a;
    public final int b;

    public d90$a(CharSequence charSequence, Layout$Alignment layout$Alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
        vl0$b vl0_bN = new vl0$b().o(charSequence).p(layout$Alignment).h(f, i).i(i2).k(f2).l(i3).n(f3);
        if (z) {
            vl0_bN.s(i4);
        }
        this.a = vl0_bN.a();
        this.b = i5;
    }

    public static /* synthetic */ int a(d90$a d90_a, d90$a d90_a2) {
        return Integer.compare(d90_a2.b, d90_a.b);
    }

    public static /* synthetic */ Comparator b() {
        return c;
    }
}
