package cn.jpush.android.s;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 implements ValueAnimator$AnimatorUpdateListener {
    final /* synthetic */ float a;
    final /* synthetic */ float b;
    final /* synthetic */ float c;
    final /* synthetic */ float d;
    final /* synthetic */ b e;

    public b$2(b bVar, float f, float f2, float f3, float f4) {
        this.e = bVar;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = this.a + (valueAnimator.getAnimatedFraction() * this.b);
        float animatedFraction2 = this.c + (valueAnimator.getAnimatedFraction() * this.d);
        this.e.a(animatedFraction);
        this.e.b(animatedFraction2);
    }
}
