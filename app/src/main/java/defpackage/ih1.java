package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ih1 extends dd5 {
    public ih1(int i) {
        j0(i);
    }

    public static float l0(j35 j35Var, float f) {
        Float f2;
        return (j35Var == null || (f2 = (Float) j35Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // defpackage.dd5
    public Animator g0(ViewGroup viewGroup, View view, j35 j35Var, j35 j35Var2) {
        float f = BitmapDescriptorFactory.HUE_RED;
        float fL0 = l0(j35Var, BitmapDescriptorFactory.HUE_RED);
        if (fL0 != 1.0f) {
            f = fL0;
        }
        return k0(view, f, 1.0f);
    }

    @Override // defpackage.dd5, defpackage.a35
    public void i(j35 j35Var) {
        super.i(j35Var);
        j35Var.a.put("android:fade:transitionAlpha", Float.valueOf(kc5.c(j35Var.b)));
    }

    @Override // defpackage.dd5
    public Animator i0(ViewGroup viewGroup, View view, j35 j35Var, j35 j35Var2) {
        kc5.e(view);
        return k0(view, l0(j35Var, 1.0f), BitmapDescriptorFactory.HUE_RED);
    }

    public final Animator k0(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        kc5.g(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) kc5.b, f2);
        objectAnimatorOfFloat.addListener(new ih1$b(view));
        a(new ih1$a(this, view));
        return objectAnimatorOfFloat;
    }
}
