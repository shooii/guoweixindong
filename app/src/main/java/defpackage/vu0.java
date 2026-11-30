package defpackage;

import android.content.Context;
import androidx.media3.exoplayer.f$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class vu0 implements Runnable {
    public final /* synthetic */ f$b a;
    public final /* synthetic */ Context b;

    public /* synthetic */ vu0(f$b f_b, Context context) {
        this.a = f_b;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f$b.d(this.a, this.b);
    }
}
