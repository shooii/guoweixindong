package defpackage;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class nu0 implements Runnable {
    public final /* synthetic */ gu1 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ Rect c;

    public /* synthetic */ nu0(gu1 gu1Var, View view, Rect rect) {
        this.a = gu1Var;
        this.b = view;
        this.c = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qu0.A(this.a, this.b, this.c);
    }
}
