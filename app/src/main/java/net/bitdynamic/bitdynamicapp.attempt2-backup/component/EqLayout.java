package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class EqLayout extends LinearLayout {
    public VerticalEqSlider a;

    public EqLayout(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.a == null || motionEvent.getAction() != 2) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        VerticalEqSlider verticalEqSlider = this.a;
        if (verticalEqSlider == null) {
            return super.onTouchEvent(motionEvent);
        }
        verticalEqSlider.dispatchTouchEvent(motionEvent);
        return true;
    }

    public void setActiveSlider(VerticalEqSlider verticalEqSlider) {
        this.a = verticalEqSlider;
    }

    public EqLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
