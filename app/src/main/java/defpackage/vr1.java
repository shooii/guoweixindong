package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class vr1 {
    public static Typeface a(Context context, CancellationSignal cancellationSignal, vr1$b[] vr1_bArr) {
        return f55.b(context, cancellationSignal, vr1_bArr, 0);
    }

    public static vr1$a b(Context context, CancellationSignal cancellationSignal, rr1 rr1Var) {
        return qr1.e(context, rr1Var, cancellationSignal);
    }

    public static Typeface c(Context context, rr1 rr1Var, int i, boolean z, int i2, Handler handler, vr1$c vr1_c) {
        jy jyVar = new jy(vr1_c, handler);
        return z ? tr1.e(context, rr1Var, jyVar, i, i2) : tr1.d(context, rr1Var, i, null, jyVar);
    }
}
