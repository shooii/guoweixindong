package defpackage;

import android.content.Context;
import androidx.media3.exoplayer.h;
import androidx.media3.exoplayer.h$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class dc1 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ h c;
    public final /* synthetic */ dv3 d;

    public /* synthetic */ dc1(Context context, boolean z, h hVar, dv3 dv3Var) {
        this.a = context;
        this.b = z;
        this.c = hVar;
        this.d = dv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        h$b.a(this.a, this.b, this.c, this.d);
    }
}
