package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class cj4 implements Runnable {
    public final /* synthetic */ hj4 a;
    public final /* synthetic */ View b;

    public /* synthetic */ cj4(hj4 hj4Var, View view) {
        this.a = hj4Var;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        hj4.R1(this.a, this.b);
    }
}
