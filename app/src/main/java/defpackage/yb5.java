package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yb5 {
    public final WeakReference a;

    public yb5(View view) {
        this.a = new WeakReference(view);
    }

    public static /* synthetic */ void a(cc5 cc5Var, View view, ValueAnimator valueAnimator) {
        cc5Var.a(view);
    }

    public yb5 b(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().alpha(f);
        }
        return this;
    }

    public void c() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long d() {
        View view = (View) this.a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public yb5 e(long j) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setDuration(j);
        }
        return this;
    }

    public yb5 f(Interpolator interpolator) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public yb5 g(ac5 ac5Var) {
        View view = (View) this.a.get();
        if (view != null) {
            h(view, ac5Var);
        }
        return this;
    }

    public final void h(View view, ac5 ac5Var) {
        if (ac5Var != null) {
            view.animate().setListener(new yb5$a(this, ac5Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public yb5 i(long j) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setStartDelay(j);
        }
        return this;
    }

    public yb5 j(cc5 cc5Var) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().setUpdateListener(cc5Var != null ? new xb5(cc5Var, view) : null);
        }
        return this;
    }

    public void k() {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public yb5 l(float f) {
        View view = (View) this.a.get();
        if (view != null) {
            view.animate().translationY(f);
        }
        return this;
    }
}
