package com.google.android.material.tabs;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator$AnimatorUpdateListener;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TabLayout$d$a implements ValueAnimator$AnimatorUpdateListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ View b;
    public final /* synthetic */ TabLayout$d c;

    public TabLayout$d$a(TabLayout$d tabLayout$d, View view, View view2) {
        this.c = tabLayout$d;
        this.a = view;
        this.b = view2;
    }

    @Override // android.animation.ValueAnimator$AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        TabLayout$d.b(this.c, this.a, this.b, valueAnimator.getAnimatedFraction());
    }
}
