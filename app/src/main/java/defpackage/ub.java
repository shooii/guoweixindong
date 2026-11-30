package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff$Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ub {
    public static final PorterDuff$Mode b = PorterDuff$Mode.SRC_IN;
    public static ub c;
    public g74 a;

    public static /* synthetic */ PorterDuff$Mode a() {
        return b;
    }

    public static synchronized ub b() {
        try {
            if (c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return c;
    }

    public static synchronized PorterDuffColorFilter e(int i, PorterDuff$Mode porterDuff$Mode) {
        return g74.k(i, porterDuff$Mode);
    }

    public static synchronized void h() {
        if (c == null) {
            ub ubVar = new ub();
            c = ubVar;
            ubVar.a = g74.g();
            c.a.t(new ub$a());
        }
    }

    public static void i(Drawable drawable, rz4 rz4Var, int[] iArr) {
        g74.v(drawable, rz4Var, iArr);
    }

    public synchronized Drawable c(Context context, int i) {
        return this.a.i(context, i);
    }

    public synchronized Drawable d(Context context, int i, boolean z) {
        return this.a.j(context, i, z);
    }

    public synchronized ColorStateList f(Context context, int i) {
        return this.a.l(context, i);
    }

    public synchronized void g(Context context) {
        this.a.r(context);
    }
}
