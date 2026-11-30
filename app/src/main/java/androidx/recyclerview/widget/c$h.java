package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$h extends AnimatorListenerAdapter {
    public final /* synthetic */ c$i a;
    public final /* synthetic */ ViewPropertyAnimator b;
    public final /* synthetic */ View c;
    public final /* synthetic */ c d;

    public c$h(c cVar, c$i c_i, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.d = cVar;
        this.a = c_i;
        this.b = viewPropertyAnimator;
        this.c = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.b.setListener(null);
        this.c.setAlpha(1.0f);
        this.c.setTranslationX(BitmapDescriptorFactory.HUE_RED);
        this.c.setTranslationY(BitmapDescriptorFactory.HUE_RED);
        this.d.C(this.a.b, false);
        this.d.r.remove(this.a.b);
        this.d.V();
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.d.D(this.a.b, false);
    }
}
