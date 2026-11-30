package cn.jpush.android.r;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Point;
import android.view.View;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$2 extends AnimatorListenerAdapter {
    final /* synthetic */ View a;
    final /* synthetic */ Point b;
    final /* synthetic */ long c;
    final /* synthetic */ a$a d;

    public a$2(View view, Point point, long j, a$a a_a) {
        this.a = view;
        this.b = point;
        this.c = j;
        this.d = a_a;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator$AnimatorListener
    public void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        try {
            this.a.animate().translationX(this.b.x).translationY(this.b.y).alpha(1.0f).setDuration(this.c).setListener(null);
            a$a a_a = this.d;
            if (a_a != null) {
                a_a.a();
            }
        } catch (Throwable unused) {
        }
    }
}
