package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class v80 implements x80 {
    @Override // defpackage.x80
    public void a(w80 w80Var) {
        g(w80Var, m(w80Var));
    }

    @Override // defpackage.x80
    public float b(w80 w80Var) {
        return j(w80Var) * 2.0f;
    }

    @Override // defpackage.x80
    public void c(w80 w80Var) {
        g(w80Var, m(w80Var));
    }

    @Override // defpackage.x80
    public float d(w80 w80Var) {
        return w80Var.f().getElevation();
    }

    @Override // defpackage.x80
    public void e(w80 w80Var, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        w80Var.a(new d94(colorStateList, f));
        View viewF = w80Var.f();
        viewF.setClipToOutline(true);
        viewF.setElevation(f2);
        g(w80Var, f3);
    }

    @Override // defpackage.x80
    public void f(w80 w80Var, ColorStateList colorStateList) {
        o(w80Var).f(colorStateList);
    }

    @Override // defpackage.x80
    public void g(w80 w80Var, float f) {
        o(w80Var).g(f, w80Var.b(), w80Var.e());
        p(w80Var);
    }

    @Override // defpackage.x80
    public void h(w80 w80Var, float f) {
        o(w80Var).h(f);
    }

    @Override // defpackage.x80
    public float i(w80 w80Var) {
        return j(w80Var) * 2.0f;
    }

    @Override // defpackage.x80
    public float j(w80 w80Var) {
        return o(w80Var).d();
    }

    @Override // defpackage.x80
    public ColorStateList k(w80 w80Var) {
        return o(w80Var).b();
    }

    @Override // defpackage.x80
    public void l(w80 w80Var, float f) {
        w80Var.f().setElevation(f);
    }

    @Override // defpackage.x80
    public float m(w80 w80Var) {
        return o(w80Var).c();
    }

    public final d94 o(w80 w80Var) {
        return (d94) w80Var.c();
    }

    public void p(w80 w80Var) {
        if (!w80Var.b()) {
            w80Var.d(0, 0, 0, 0);
            return;
        }
        float fM = m(w80Var);
        float fJ = j(w80Var);
        int iCeil = (int) Math.ceil(e94.a(fM, fJ, w80Var.e()));
        int iCeil2 = (int) Math.ceil(e94.b(fM, fJ, w80Var.e()));
        w80Var.d(iCeil, iCeil2, iCeil, iCeil2);
    }

    @Override // defpackage.x80
    public void n() {
    }
}
