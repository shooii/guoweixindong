package defpackage;

import android.os.Bundle;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class h53$e {
    public h53$d a;
    public CharSequence b;
    public CharSequence c;
    public boolean d = false;

    public void a(Bundle bundle) {
        if (this.d) {
            bundle.putCharSequence("android.summaryText", this.c);
        }
        CharSequence charSequence = this.b;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String strC = c();
        if (strC != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strC);
        }
    }

    public abstract void b(g53 g53Var);

    public abstract String c();

    public RemoteViews d(g53 g53Var) {
        return null;
    }

    public RemoteViews e(g53 g53Var) {
        return null;
    }

    public RemoteViews f(g53 g53Var) {
        return null;
    }

    public void g(h53$d h53_d) {
        if (this.a != h53_d) {
            this.a = h53_d;
            if (h53_d != null) {
                h53_d.p(this);
            }
        }
    }
}
