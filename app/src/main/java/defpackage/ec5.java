package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.View$OnAttachStateChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ec5 extends go {
    public static boolean f;
    public static int g = e14.a;
    public final View a;
    public final ec5$a b;
    public View$OnAttachStateChangeListener c;
    public boolean d;
    public boolean e;

    public ec5(View view) {
        this.a = (View) cw3.d(view);
        this.b = new ec5$a(view);
    }

    @Override // defpackage.dw4
    public void a(aj4 aj4Var) {
        this.b.d(aj4Var);
    }

    @Override // defpackage.go, defpackage.dw4
    public void c(Drawable drawable) {
        super.c(drawable);
        i();
    }

    @Override // defpackage.go, defpackage.dw4
    public void d(Drawable drawable) {
        super.d(drawable);
        this.b.b();
        if (this.d) {
            return;
        }
        j();
    }

    @Override // defpackage.dw4
    public void e(q54 q54Var) {
        k(q54Var);
    }

    @Override // defpackage.dw4
    public void f(aj4 aj4Var) {
        this.b.k(aj4Var);
    }

    @Override // defpackage.dw4
    public q54 getRequest() {
        Object objH = h();
        if (objH != null) {
            if (objH instanceof q54) {
                return (q54) objH;
            }
            xm5.a("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    public final Object h() {
        return this.a.getTag(g);
    }

    public final void i() {
        View$OnAttachStateChangeListener view$OnAttachStateChangeListener = this.c;
        if (view$OnAttachStateChangeListener == null || this.e) {
            return;
        }
        this.a.addOnAttachStateChangeListener(view$OnAttachStateChangeListener);
        this.e = true;
    }

    public final void j() {
        View$OnAttachStateChangeListener view$OnAttachStateChangeListener = this.c;
        if (view$OnAttachStateChangeListener == null || !this.e) {
            return;
        }
        this.a.removeOnAttachStateChangeListener(view$OnAttachStateChangeListener);
        this.e = false;
    }

    public final void k(Object obj) {
        f = true;
        this.a.setTag(g, obj);
    }

    public String toString() {
        return "Target for: " + this.a;
    }
}
