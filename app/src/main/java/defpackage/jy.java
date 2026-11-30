package defpackage;

import android.graphics.Typeface;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jy {
    public final vr1$c a;
    public final Handler b;

    public jy(vr1$c vr1_c, Handler handler) {
        this.a = vr1_c;
        this.b = handler;
    }

    public final void a(int i) {
        this.b.post(new jy$b(this, this.a, i));
    }

    public void b(tr1$e tr1_e) {
        if (tr1_e.a()) {
            c(tr1_e.a);
        } else {
            a(tr1_e.b);
        }
    }

    public final void c(Typeface typeface) {
        this.b.post(new jy$a(this, this.a, typeface));
    }
}
