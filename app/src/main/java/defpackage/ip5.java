package defpackage;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ip5 extends zo5 {
    public ip5(Context context, String str, Handler handler) {
        super(context, str, handler);
    }

    public static String w(ho5 ho5Var) {
        return ho5Var == null ? "" : ho5Var.b();
    }

    public static void x(ho5 ho5Var, long j) {
        if (ho5Var != null) {
            ho5Var.f = j;
        }
    }

    public static int y(ho5 ho5Var) {
        if (ho5Var == null) {
            return -113;
        }
        return ho5Var.c;
    }

    public static long z(ho5 ho5Var) {
        if (ho5Var == null) {
            return 0L;
        }
        return ho5Var.f;
    }

    @Override // defpackage.zo5
    public final /* bridge */ /* synthetic */ void e(Object obj, long j) {
        x((ho5) obj, j);
    }

    @Override // defpackage.zo5
    public final long h() {
        return wo5.a;
    }

    @Override // defpackage.zo5
    public final /* synthetic */ String i(Object obj) {
        return w((ho5) obj);
    }

    @Override // defpackage.zo5
    public final /* synthetic */ int l(Object obj) {
        return y((ho5) obj);
    }

    @Override // defpackage.zo5
    public final long m() {
        return wo5.b;
    }

    @Override // defpackage.zo5
    public final /* synthetic */ long o(Object obj) {
        return z((ho5) obj);
    }
}
