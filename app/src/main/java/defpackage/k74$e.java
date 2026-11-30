package defpackage;

import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class k74$e {
    public static /* synthetic */ void a(k74$e k74_e, Typeface typeface) {
        k74_e.g(typeface);
    }

    public static /* synthetic */ void b(k74$e k74_e, int i) {
        k74_e.f(i);
    }

    public static Handler e(Handler handler) {
        return handler == null ? new Handler(Looper.getMainLooper()) : handler;
    }

    public final void c(int i, Handler handler) {
        e(handler).post(new m74(this, i));
    }

    public final void d(Typeface typeface, Handler handler) {
        e(handler).post(new l74(this, typeface));
    }

    public abstract void f(int i);

    public abstract void g(Typeface typeface);
}
