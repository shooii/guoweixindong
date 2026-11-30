package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class yv4 implements Runnable {
    public final /* synthetic */ cw4 a;
    public final /* synthetic */ Bitmap b;

    public /* synthetic */ yv4(cw4 cw4Var, Bitmap bitmap) {
        this.a = cw4Var;
        this.b = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cw4.d(this.a, this.b);
    }
}
