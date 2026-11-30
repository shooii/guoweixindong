package defpackage;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class qm0 {
    public static final String a = f85.A0(0);
    public static final String b = f85.A0(1);
    public static final String c = f85.A0(2);
    public static final String d = f85.A0(3);
    public static final String e = f85.A0(4);

    public static ArrayList a(Spanned spanned) {
        ArrayList arrayList = new ArrayList();
        for (i94 i94Var : (i94[]) spanned.getSpans(0, spanned.length(), i94.class)) {
            arrayList.add(b(spanned, i94Var, 1, i94Var.b()));
        }
        for (lx4 lx4Var : (lx4[]) spanned.getSpans(0, spanned.length(), lx4.class)) {
            arrayList.add(b(spanned, lx4Var, 2, lx4Var.b()));
        }
        for (w32 w32Var : (w32[]) spanned.getSpans(0, spanned.length(), w32.class)) {
            arrayList.add(b(spanned, w32Var, 3, null));
        }
        for (xd5 xd5Var : (xd5[]) spanned.getSpans(0, spanned.length(), xd5.class)) {
            arrayList.add(b(spanned, xd5Var, 4, xd5Var.b()));
        }
        return arrayList;
    }

    public static Bundle b(Spanned spanned, Object obj, int i, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(a, spanned.getSpanStart(obj));
        bundle2.putInt(b, spanned.getSpanEnd(obj));
        bundle2.putInt(c, spanned.getSpanFlags(obj));
        bundle2.putInt(d, i);
        if (bundle != null) {
            bundle2.putBundle(e, bundle);
        }
        return bundle2;
    }

    public static void c(Bundle bundle, Spannable spannable) {
        int i = bundle.getInt(a);
        int i2 = bundle.getInt(b);
        int i3 = bundle.getInt(c);
        int i4 = bundle.getInt(d, -1);
        Bundle bundle2 = bundle.getBundle(e);
        if (i4 == 1) {
            spannable.setSpan(i94.a((Bundle) fw3.n(bundle2)), i, i2, i3);
            return;
        }
        if (i4 == 2) {
            spannable.setSpan(lx4.a((Bundle) fw3.n(bundle2)), i, i2, i3);
        } else if (i4 == 3) {
            spannable.setSpan(new w32(), i, i2, i3);
        } else {
            if (i4 != 4) {
                return;
            }
            spannable.setSpan(xd5.a((Bundle) fw3.n(bundle2)), i, i2, i3);
        }
    }
}
