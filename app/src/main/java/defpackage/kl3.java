package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class kl3 implements View$OnTouchListener {
    public final /* synthetic */ nl3 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ pl3 f;

    public /* synthetic */ kl3(nl3 nl3Var, int i, int i2, int i3, int i4, pl3 pl3Var) {
        this.a = nl3Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = pl3Var;
    }

    @Override // android.view.View$OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return nl3.d(this.a, this.b, this.c, this.d, this.e, this.f, view, motionEvent);
    }
}
