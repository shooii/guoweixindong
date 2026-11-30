package defpackage;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gt3$a implements yl3 {
    public final /* synthetic */ gt3 a;

    public gt3$a(gt3 gt3Var) {
        this.a = gt3Var;
    }

    @Override // defpackage.yl3
    public void a(float f, float f2) {
        if (gt3.a(this.a).e()) {
            return;
        }
        gt3.b(this.a);
        gt3.k(this.a).postTranslate(f, f2);
        gt3.q(this.a);
        ViewParent parent = gt3.r(this.a).getParent();
        if (!gt3.s(this.a) || gt3.a(this.a).e() || gt3.t(this.a)) {
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else if ((gt3.u(this.a) == 2 || ((gt3.u(this.a) == 0 && f >= 1.0f) || ((gt3.u(this.a) == 1 && f <= -1.0f) || ((gt3.v(this.a) == 0 && f2 >= 1.0f) || (gt3.v(this.a) == 1 && f2 <= -1.0f))))) && parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // defpackage.yl3
    public void b(float f, float f2, float f3) {
        if (this.a.K() < gt3.e(this.a) || f < 1.0f) {
            gt3.f(this.a);
            gt3.k(this.a).postScale(f, f, f2, f3);
            gt3.q(this.a);
        }
    }

    @Override // defpackage.yl3
    public void c(float f, float f2, float f3, float f4) {
        gt3 gt3Var = this.a;
        gt3.x(gt3Var, new gt3$f(gt3Var, gt3.r(gt3Var).getContext()));
        gt3$f gt3_fW = gt3.w(this.a);
        gt3 gt3Var2 = this.a;
        int iC = gt3.c(gt3Var2, gt3.r(gt3Var2));
        gt3 gt3Var3 = this.a;
        gt3_fW.b(iC, gt3.d(gt3Var3, gt3.r(gt3Var3)), (int) f3, (int) f4);
        gt3.r(this.a).post(gt3.w(this.a));
    }
}
