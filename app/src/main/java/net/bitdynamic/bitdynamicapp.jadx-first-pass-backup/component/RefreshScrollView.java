package net.bitdynamic.bitdynamicapp.component;

import defpackage.*;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class RefreshScrollView extends NestedScrollView {
    public View.OnTouchListener F;

    public RefreshScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        View.OnTouchListener view.OnTouchListener = this.F;
        if (view.OnTouchListener != null) {
            view.OnTouchListener.onTouch(this, motionEvent);
        }
        return super/*android.view.View*/.dispatchTouchEvent(motionEvent);
    }

    public void setOnTouchEventListener(View.OnTouchListener view.OnTouchListener) {
        this.F = view.OnTouchListener;
    }
}
