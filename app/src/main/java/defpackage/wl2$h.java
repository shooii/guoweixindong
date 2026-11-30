package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wl2$h implements View$OnTouchListener {
    public final /* synthetic */ wl2 a;

    public wl2$h(wl2 wl2Var) {
        this.a = wl2Var;
    }

    @Override // android.view.View$OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        PopupWindow popupWindow;
        int action = motionEvent.getAction();
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (action == 0 && (popupWindow = this.a.F) != null && popupWindow.isShowing() && x >= 0 && x < this.a.F.getWidth() && y >= 0 && y < this.a.F.getHeight()) {
            wl2 wl2Var = this.a;
            wl2Var.B.postDelayed(wl2Var.w, 250L);
            return false;
        }
        if (action != 1) {
            return false;
        }
        wl2 wl2Var2 = this.a;
        wl2Var2.B.removeCallbacks(wl2Var2.w);
        return false;
    }
}
