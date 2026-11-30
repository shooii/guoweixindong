package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class us2 {
    public static cl0 a(int i) {
        if (i != 0) {
            return i != 1 ? b() : new um0();
        }
        return new f94();
    }

    public static cl0 b() {
        return new f94();
    }

    public static l61 c() {
        return new l61();
    }

    public static void d(View view, float f) {
        Drawable background = view.getBackground();
        if (background instanceof ts2) {
            ((ts2) background).N(f);
        }
    }

    public static void e(View view) {
        Drawable background = view.getBackground();
        if (background instanceof ts2) {
            f(view, (ts2) background);
        }
    }

    public static void f(View view, ts2 ts2Var) {
        if (ts2Var.G()) {
            ts2Var.Q(lc5.b(view));
        }
    }
}
