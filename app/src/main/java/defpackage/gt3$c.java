package defpackage;

import android.graphics.RectF;
import android.view.GestureDetector$OnDoubleTapListener;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gt3$c implements GestureDetector$OnDoubleTapListener {
    public final /* synthetic */ gt3 a;

    public gt3$c(gt3 gt3Var) {
        this.a = gt3Var;
    }

    @Override // android.view.GestureDetector$OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent motionEvent) {
        try {
            float fK = this.a.K();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float fI = this.a.I();
            gt3 gt3Var = this.a;
            if (fK < fI) {
                gt3Var.g0(gt3Var.I(), x, y, true);
            } else if (fK < gt3Var.I() || fK >= this.a.H()) {
                gt3 gt3Var2 = this.a;
                gt3Var2.g0(gt3Var2.J(), x, y, true);
            } else {
                gt3 gt3Var3 = this.a;
                gt3Var3.g0(gt3Var3.H(), x, y, true);
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        return true;
    }

    @Override // android.view.GestureDetector$OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector$OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        if (gt3.i(this.a) != null) {
            gt3.i(this.a).onClick(gt3.r(this.a));
        }
        RectF rectFB = this.a.B();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        gt3.j(this.a);
        if (rectFB == null) {
            return false;
        }
        if (!rectFB.contains(x, y)) {
            gt3.m(this.a);
            return false;
        }
        rectFB.width();
        rectFB.height();
        gt3.l(this.a);
        return true;
    }
}
