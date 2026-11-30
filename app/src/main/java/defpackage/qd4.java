package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager$LayoutParams;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qd4 extends View {
    public Window a;
    public i62$i b;

    public qd4(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setBackgroundColor(-1);
        setAlpha(BitmapDescriptorFactory.HUE_RED);
        setElevation(Float.MAX_VALUE);
    }

    public static /* synthetic */ void a(qd4 qd4Var, ValueAnimator valueAnimator) {
        qd4Var.getClass();
        wn2.a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        qd4Var.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ float b(qd4 qd4Var) {
        return qd4Var.getBrightness();
    }

    public static /* synthetic */ void c(qd4 qd4Var, float f) {
        qd4Var.setBrightness(f);
    }

    public static /* synthetic */ ValueAnimator d(qd4 qd4Var, Runnable runnable) {
        return qd4Var.e(runnable);
    }

    private float getBrightness() {
        Window window = this.a;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        wn2.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    private void setBrightness(float f) {
        if (this.a == null) {
            wn2.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f)) {
            wn2.c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager$LayoutParams attributes = this.a.getAttributes();
        attributes.screenBrightness = f;
        this.a.setAttributes(attributes);
        wn2.a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(i62$i i62_i) {
        wn2.a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public final ValueAnimator e(Runnable runnable) {
        wn2.a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(BitmapDescriptorFactory.HUE_RED, 1.0f);
        valueAnimatorOfFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new od4(this));
        valueAnimatorOfFloat.addListener(new qd4$b(this, runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    public final void f(Window window) {
        StringBuilder sb = new StringBuilder("updateScreenFlash: is new window null = ");
        sb.append(window == null);
        sb.append(",  is new window same as previous = ");
        sb.append(window == this.a);
        wn2.a("ScreenFlashView", sb.toString());
        if (this.a != window) {
            this.b = window == null ? null : new qd4$a(this);
        }
    }

    public i62$i getScreenFlash() {
        return this.b;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(b40 b40Var) {
        wy4.b();
    }

    public void setScreenFlashWindow(Window window) {
        wy4.b();
        f(window);
        this.a = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public qd4(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public qd4(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public qd4(Context context) {
        this(context, null);
    }
}
