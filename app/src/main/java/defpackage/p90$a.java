package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p90$a extends AnimatorListenerAdapter {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ BitmapDrawable b;
    public final /* synthetic */ View c;
    public final /* synthetic */ float d;
    public final /* synthetic */ p90 e;

    public p90$a(p90 p90Var, ViewGroup viewGroup, BitmapDrawable bitmapDrawable, View view, float f) {
        this.e = p90Var;
        this.a = viewGroup;
        this.b = bitmapDrawable;
        this.c = view;
        this.d = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        kc5.b(this.a).b(this.b);
        kc5.g(this.c, this.d);
    }
}
