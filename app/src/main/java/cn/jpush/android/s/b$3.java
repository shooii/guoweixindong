package cn.jpush.android.s;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup$LayoutParams;
import cn.jpush.android.helper.Logger;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$3 extends AnimatorListenerAdapter {
    final /* synthetic */ ViewGroup$LayoutParams a;
    final /* synthetic */ int b;
    final /* synthetic */ b c;

    public b$3(b bVar, ViewGroup$LayoutParams viewGroup$LayoutParams, int i) {
        this.c = bVar;
        this.a = viewGroup$LayoutParams;
        this.b = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        Logger.d("InAppSWTouchListener", "[onAnimationEnd] ...");
        if (b.b(this.c) != null) {
            b.b(this.c).a(b.c(this.c), b.d(this.c));
        }
        b.c(this.c).setAlpha(1.0f);
        b.c(this.c).setTranslationY(BitmapDescriptorFactory.HUE_RED);
        this.a.width = this.b;
        b.c(this.c).setLayoutParams(this.a);
    }
}
