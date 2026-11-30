package defpackage;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ca {
    public static /* synthetic */ void a(View view, ValueAnimator valueAnimator) {
        view.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        view.requestLayout();
    }

    public static /* synthetic */ void b(View view, ValueAnimator valueAnimator) {
        view.getLayoutParams().height = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        view.requestLayout();
    }

    public static void c(View view) {
        try {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), 0);
            valueAnimatorOfInt.addUpdateListener(new aa(view));
            valueAnimatorOfInt.addListener(new ca$a(view));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
        } catch (Exception e) {
            e.printStackTrace();
            view.setVisibility(8);
        }
    }

    public static void d(View view) {
        try {
            view.measure(-1, -2);
            int measuredHeight = view.getMeasuredHeight();
            view.getLayoutParams().height = 0;
            view.setVisibility(0);
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, measuredHeight);
            valueAnimatorOfInt.addUpdateListener(new ba(view));
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
        } catch (Exception e) {
            e.printStackTrace();
            view.setVisibility(0);
        }
    }
}
