package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ay3 implements Runnable {
    public final /* synthetic */ hy3 a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ ay3(hy3 hy3Var, Bitmap bitmap) {
        this.a = hy3Var;
        this.b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        gy3.f(this.a, this.b);
    }
}
