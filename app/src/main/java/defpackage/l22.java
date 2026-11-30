package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class l22 implements View$OnTouchListener {
    public final /* synthetic */ t32 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ View c;

    public /* synthetic */ l22(t32 t32Var, View view, View view2) {
        this.a = t32Var;
        this.b = view;
        this.c = view2;
    }

    @Override // android.view.View$OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return t32.f2(this.a, this.b, this.c, view, motionEvent);
    }
}
