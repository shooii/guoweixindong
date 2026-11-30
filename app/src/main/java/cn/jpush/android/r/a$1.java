package cn.jpush.android.r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 extends AnimatorListenerAdapter {
    final /* synthetic */ a$a a;

    public a$1(a$a a_a) {
        this.a = a_a;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        try {
            a$a a_a = this.a;
            if (a_a != null) {
                a_a.a();
            }
        } catch (Throwable unused) {
        }
    }
}
