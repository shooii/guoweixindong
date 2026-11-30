package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$c extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ e b;

    public e$c(e eVar) {
        this.b = eVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.a) {
            this.a = false;
            return;
        }
        float fFloatValue = ((Float) this.b.z.getAnimatedValue()).floatValue();
        e eVar = this.b;
        if (fFloatValue == BitmapDescriptorFactory.HUE_RED) {
            eVar.A = 0;
            eVar.y(0);
        } else {
            eVar.A = 2;
            eVar.v();
        }
    }
}
