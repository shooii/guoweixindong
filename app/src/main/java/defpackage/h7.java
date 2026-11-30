package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class h7 implements View$OnTouchListener {
    public final /* synthetic */ i7$a a;

    public /* synthetic */ h7(i7$a i7_a) {
        this.a = i7_a;
    }

    @Override // android.view.View$OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return i7$a.N(this.a, view, motionEvent);
    }
}
