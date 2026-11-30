package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.view.WindowManager.LayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BleServices$e implements View.OnTouchListener {
    public int a;
    public float b;
    public final /* synthetic */ WindowManager.LayoutParams c;
    public final /* synthetic */ BleServices d;

    public BleServices$e(BleServices bleServices, WindowManager.LayoutParams windowManager$LayoutParams) {
        this.d = bleServices;
        this.c = windowManager$LayoutParams;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            try {
                this.a = this.c.y;
                this.b = motionEvent.getRawY();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }
        if (action != 1 && action != 2 && action != 3) {
            return false;
        }
        try {
            this.c.y = this.a + ((int) (motionEvent.getRawY() - this.b));
            BleServices.v(this.d).updateViewLayout(BleServices.r(this.d), this.c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return true;
    }
}
