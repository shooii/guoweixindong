package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class r43 implements Runnable {
    public final /* synthetic */ p43$e a;
    public final /* synthetic */ Context b;

    public /* synthetic */ r43(p43$e p43_e, Context context) {
        this.a = p43_e;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p43$e.a(this.a, this.b);
    }
}
