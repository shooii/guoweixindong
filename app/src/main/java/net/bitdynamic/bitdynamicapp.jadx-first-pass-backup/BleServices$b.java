package net.bitdynamic.bitdynamicapp;

import defpackage.*;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import android.view.WindowManager.LayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BleServices$b implements View.OnTouchListener {
    public int a;
    public int b;
    public float c;
    public float d;
    public final /* synthetic */ WindowManager.LayoutParams e;
    public final /* synthetic */ int f;
    public final /* synthetic */ BleServices g;

    public BleServices$b(BleServices bleServices, WindowManager.LayoutParams windowManager.LayoutParams, int i) {
        this.g = bleServices;
        this.e = windowManager.LayoutParams;
        this.f = i;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            try {
                WindowManager.LayoutParams windowManager.LayoutParams = this.e;
                this.a = windowManager.LayoutParams.x;
                this.b = windowManager.LayoutParams.y;
                this.c = motionEvent.getRawX();
                this.d = motionEvent.getRawY();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                try {
                    this.e.x = this.a + ((int) (this.c - motionEvent.getRawX()));
                    this.e.y = this.b + ((int) (this.d - motionEvent.getRawY()));
                    BleServices.r(this.g).setBackgroundResource(R.drawable.b);
                    BleServices.v(this.g).updateViewLayout(BleServices.r(this.g), this.e);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        try {
            int rawX = this.a + ((int) (this.c - motionEvent.getRawX()));
            int width = (this.f - view.getWidth()) / 2;
            WindowManager.LayoutParams windowManager.LayoutParams2 = this.e;
            if (rawX >= width) {
                windowManager.LayoutParams2.x = this.f - view.getWidth();
                BleServices.r(this.g).setBackgroundResource(R.drawable.d);
            } else {
                windowManager.LayoutParams2.x = 0;
                BleServices.r(this.g).setBackgroundResource(R.drawable.c);
            }
            this.e.y = this.b + ((int) (this.d - motionEvent.getRawY()));
            BleServices.v(this.g).updateViewLayout(BleServices.r(this.g), this.e);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return true;
    }
}
