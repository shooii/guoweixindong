package defpackage;

import android.view.GestureDetector$SimpleOnGestureListener;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gt3$b extends GestureDetector$SimpleOnGestureListener {
    public final /* synthetic */ gt3 a;

    public gt3$b(gt3 gt3Var) {
        this.a = gt3Var;
    }

    @Override // android.view.GestureDetector$SimpleOnGestureListener, android.view.GestureDetector$OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        gt3.h(this.a);
        return false;
    }

    @Override // android.view.GestureDetector$SimpleOnGestureListener, android.view.GestureDetector$OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
        if (gt3.g(this.a) != null) {
            gt3.g(this.a).onLongClick(gt3.r(this.a));
        }
    }
}
