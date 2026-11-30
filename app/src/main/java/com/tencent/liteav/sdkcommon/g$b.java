package com.tencent.liteav.sdkcommon;

import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;
import android.view.ViewGroup$LayoutParams;
import android.view.WindowManager$LayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class g$b implements View$OnTouchListener {
    final /* synthetic */ g a;
    private int b;
    private int c;

    private g$b(g gVar) {
        this.a = gVar;
    }

    @Override // android.view.View$OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.b = (int) motionEvent.getRawX();
            this.c = (int) motionEvent.getRawY();
        } else if (action == 2) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int i = rawX - this.b;
            int i2 = rawY - this.c;
            WindowManager$LayoutParams windowManager$LayoutParams = this.a.b;
            int i3 = windowManager$LayoutParams.x + i;
            windowManager$LayoutParams.x = i3;
            windowManager$LayoutParams.y += i2;
            this.b = rawX;
            this.c = rawY;
            windowManager$LayoutParams.x = Math.max(i3, 0);
            WindowManager$LayoutParams windowManager$LayoutParams2 = this.a.b;
            windowManager$LayoutParams2.y = Math.max(windowManager$LayoutParams2.y, 0);
            g gVar = this.a;
            WindowManager$LayoutParams windowManager$LayoutParams3 = gVar.b;
            int i4 = windowManager$LayoutParams3.x;
            DisplayMetrics displayMetrics = gVar.a;
            int i5 = displayMetrics.widthPixels;
            if (i4 + i5 > i5) {
                windowManager$LayoutParams3.width = i5 - i4;
            } else {
                windowManager$LayoutParams3.width = i5;
            }
            int i6 = gVar.n;
            windowManager$LayoutParams3.height = i6;
            if (gVar.m) {
                i6 /= 2;
                windowManager$LayoutParams3.height = i6;
            }
            int i7 = windowManager$LayoutParams3.y;
            int i8 = i6 + i7;
            int i9 = displayMetrics.heightPixels;
            if (i8 > i9) {
                windowManager$LayoutParams3.height = i9 - i7;
            }
            ViewGroup$LayoutParams layoutParams = gVar.k.getLayoutParams();
            layoutParams.height = this.a.b();
            this.a.k.setLayoutParams(layoutParams);
            g gVar2 = this.a;
            gVar2.f.updateViewLayout(view, gVar2.b);
        }
        view.performClick();
        return false;
    }

    public /* synthetic */ g$b(g gVar, byte b) {
        this(gVar);
    }
}
