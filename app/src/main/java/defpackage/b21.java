package defpackage;

import android.content.Context;
import android.content.res.Resources$Theme;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b21 implements h03 {
    public final Context a;
    public final b21$e b;

    public b21(Context context, b21$e b21_e) {
        this.a = context.getApplicationContext();
        this.b = b21_e;
    }

    public static i03 c(Context context) {
        return new b21$a(context);
    }

    public static i03 e(Context context) {
        return new b21$b(context);
    }

    public static i03 g(Context context) {
        return new b21$c(context);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return f((Integer) obj);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return d((Integer) obj, i, i2, jn3Var);
    }

    public h03$a d(Integer num, int i, int i2, jn3 jn3Var) {
        Resources$Theme resources$Theme = (Resources$Theme) jn3Var.c(c74.b);
        return new h03$a(new j63(num), new b21$d(resources$Theme, resources$Theme != null ? resources$Theme.getResources() : this.a.getResources(), this.b, num.intValue()));
    }

    public boolean f(Integer num) {
        return true;
    }
}
