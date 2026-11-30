package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rx1$a extends sm0 {
    public final Handler d;
    public final int e;
    public final long f;
    public Bitmap g;

    public rx1$a(Handler handler, int i, long j) {
        this.d = handler;
        this.e = i;
        this.f = j;
    }

    @Override // defpackage.dw4
    public /* bridge */ /* synthetic */ void b(Object obj, b35 b35Var) {
        i((Bitmap) obj, b35Var);
    }

    @Override // defpackage.dw4
    public void d(Drawable drawable) {
        this.g = null;
    }

    public Bitmap h() {
        return this.g;
    }

    public void i(Bitmap bitmap, b35 b35Var) {
        this.g = bitmap;
        this.d.sendMessageAtTime(this.d.obtainMessage(1, this), this.f);
    }
}
