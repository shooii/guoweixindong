package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ru0 implements Runnable {
    public final /* synthetic */ qu0 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ qu0$a c;

    public /* synthetic */ ru0(qu0 qu0Var, View view, qu0$a qu0_a) {
        this.a = qu0Var;
        this.b = view;
        this.c = qu0_a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qu0$f.a(this.a, this.b, this.c);
    }
}
