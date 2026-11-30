package defpackage;

import android.view.GestureDetector$SimpleOnGestureListener;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ni5$c extends GestureDetector$SimpleOnGestureListener {
    public final /* synthetic */ ni5 a;

    public ni5$c(ni5 ni5Var) {
        this.a = ni5Var;
    }

    @Override // android.view.GestureDetector$SimpleOnGestureListener, android.view.GestureDetector$OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        motionEvent.getClass();
        ni5.b(this.a, motionEvent.getX());
        ni5.c(this.a, motionEvent.getY());
        ni5.a(this.a, 1);
        return true;
    }
}
