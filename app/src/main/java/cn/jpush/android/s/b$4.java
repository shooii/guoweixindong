package cn.jpush.android.s;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import android.view.ViewGroup$LayoutParams;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$4 implements ValueAnimator$AnimatorUpdateListener {
    final /* synthetic */ ViewGroup$LayoutParams a;
    final /* synthetic */ b b;

    public b$4(b bVar, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        this.b = bVar;
        this.a = viewGroup$LayoutParams;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.a.width = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        b.c(this.b).setLayoutParams(this.a);
    }
}
