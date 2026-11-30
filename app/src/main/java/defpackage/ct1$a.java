package defpackage;

import android.animation.Animator;
import android.view.animation.Animation;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ct1$a {
    public final Animation a;
    public final Animator b;

    public ct1$a(Animation animation) {
        this.a = animation;
        this.b = null;
        if (animation != null) {
            return;
        }
        uk5.a("Animation cannot be null");
        throw null;
    }

    public ct1$a(Animator animator) {
        this.a = null;
        this.b = animator;
        if (animator != null) {
            return;
        }
        uk5.a("Animator cannot be null");
        throw null;
    }
}
