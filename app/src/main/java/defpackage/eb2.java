package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class eb2 implements View$OnTouchListener {
    public final /* synthetic */ cb2$b a;

    public /* synthetic */ eb2(cb2$b cb2_b) {
        this.a = cb2_b;
    }

    @Override // android.view.View$OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return cb2$b.O(this.a, view, motionEvent);
    }
}
