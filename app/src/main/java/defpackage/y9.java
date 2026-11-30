package defpackage;

import android.graphics.drawable.Animatable2$AnimationCallback;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class y9 {
    public Animatable2$AnimationCallback a;

    public Animatable2$AnimationCallback a() {
        Animatable2$AnimationCallback animatable2$AnimationCallback = this.a;
        if (animatable2$AnimationCallback != null) {
            return animatable2$AnimationCallback;
        }
        y9$a y9_a = new y9$a(this);
        this.a = y9_a;
        return y9_a;
    }

    public void b(Drawable drawable) {
    }

    public void c(Drawable drawable) {
    }
}
