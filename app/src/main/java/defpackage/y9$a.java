package defpackage;

import android.graphics.drawable.Animatable2$AnimationCallback;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y9$a extends Animatable2$AnimationCallback {
    public final /* synthetic */ y9 a;

    public y9$a(y9 y9Var) {
        this.a = y9Var;
    }

    @Override // android.graphics.drawable.Animatable2$AnimationCallback
    public void onAnimationEnd(Drawable drawable) {
        this.a.b(drawable);
    }

    @Override // android.graphics.drawable.Animatable2$AnimationCallback
    public void onAnimationStart(Drawable drawable) {
        this.a.c(drawable);
    }
}
