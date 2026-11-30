package defpackage;

import android.app.Activity;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class m43 implements Runnable {
    public final /* synthetic */ n43 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Activity c;

    public /* synthetic */ m43(n43 n43Var, View view, Activity activity) {
        this.a = n43Var;
        this.b = view;
        this.c = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n43.a(this.a, this.b, this.c);
    }
}
