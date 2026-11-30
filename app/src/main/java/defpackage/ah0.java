package defpackage;

import android.content.IntentSender$SendIntentException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ah0 implements Runnable {
    public final /* synthetic */ xg0$g a;
    public final /* synthetic */ int b;
    public final /* synthetic */ IntentSender$SendIntentException c;

    public /* synthetic */ ah0(xg0$g xg0_g, int i, IntentSender$SendIntentException intentSender$SendIntentException) {
        this.a = xg0_g;
        this.b = i;
        this.c = intentSender$SendIntentException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xg0$g.p(this.a, this.b, this.c);
    }
}
