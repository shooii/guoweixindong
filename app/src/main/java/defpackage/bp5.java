package defpackage;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bp5 extends zo5 {
    public bp5(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    public static String w(cp5 cp5Var) {
        return cp5Var == null ? "" : cp5Var.b();
    }

    public static void x(cp5 cp5Var, long j) {
        if (cp5Var != null) {
            cp5Var.t = j;
        }
    }

    public static int y(cp5 cp5Var) {
        if (cp5Var == null) {
            return 99;
        }
        return cp5Var.s;
    }

    public static long z(cp5 cp5Var) {
        if (cp5Var == null) {
            return 0L;
        }
        return cp5Var.t;
    }

    @Override // defpackage.zo5
    public final /* bridge */ /* synthetic */ void e(Object obj, long j) {
        x((cp5) obj, j);
    }

    @Override // defpackage.zo5
    public final long h() {
        return wo5.c;
    }

    @Override // defpackage.zo5
    public final /* synthetic */ String i(Object obj) {
        return w((cp5) obj);
    }

    @Override // defpackage.zo5
    public final /* synthetic */ int l(Object obj) {
        return y((cp5) obj);
    }

    @Override // defpackage.zo5
    public final long m() {
        return wo5.d;
    }

    @Override // defpackage.zo5
    public final /* synthetic */ long o(Object obj) {
        return z((cp5) obj);
    }
}
