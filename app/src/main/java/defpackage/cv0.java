package defpackage;

import android.content.Context;
import androidx.media3.exoplayer.f$c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class cv0 implements Runnable {
    public final /* synthetic */ f$c a;
    public final /* synthetic */ Context b;

    public /* synthetic */ cv0(f$c f_c, Context context) {
        this.a = f_c;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f$c.f(this.a, this.b);
    }
}
