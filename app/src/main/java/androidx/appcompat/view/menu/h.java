package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow$OnDismissListener;
import defpackage.t04;
import defpackage.ty1;
import defpackage.va5;
import defpackage.zw2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h {
    public final Context a;
    public final e b;
    public final boolean c;
    public final int d;
    public final int e;
    public View f;
    public int g;
    public boolean h;
    public i$a i;
    public zw2 j;
    public PopupWindow$OnDismissListener k;
    public final PopupWindow$OnDismissListener l;

    public h(Context context, e eVar, View view, boolean z, int i, int i2) {
        this.g = 8388611;
        this.l = new h$a(this);
        this.a = context;
        this.b = eVar;
        this.f = view;
        this.c = z;
        this.d = i;
        this.e = i2;
    }

    public final zw2 a() {
        Display defaultDisplay = ((WindowManager) this.a.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        h$b.a(defaultDisplay, point);
        zw2 bVar = Math.min(point.x, point.y) >= this.a.getResources().getDimensionPixelSize(t04.a) ? new b(this.a, this.f, this.d, this.e, this.c) : new k(this.a, this.b, this.f, this.d, this.e, this.c);
        bVar.j(this.b);
        bVar.u(this.l);
        bVar.p(this.f);
        bVar.d(this.i);
        bVar.r(this.h);
        bVar.s(this.g);
        return bVar;
    }

    public void b() {
        if (d()) {
            this.j.dismiss();
        }
    }

    public zw2 c() {
        zw2 zw2Var = this.j;
        if (zw2Var != null) {
            return zw2Var;
        }
        zw2 zw2VarA = a();
        this.j = zw2VarA;
        return zw2VarA;
    }

    public boolean d() {
        zw2 zw2Var = this.j;
        return zw2Var != null && zw2Var.a();
    }

    public void e() {
        this.j = null;
        PopupWindow$OnDismissListener popupWindow$OnDismissListener = this.k;
        if (popupWindow$OnDismissListener != null) {
            popupWindow$OnDismissListener.onDismiss();
        }
    }

    public void f(View view) {
        this.f = view;
    }

    public void g(boolean z) {
        this.h = z;
        zw2 zw2Var = this.j;
        if (zw2Var != null) {
            zw2Var.r(z);
        }
    }

    public void h(int i) {
        this.g = i;
    }

    public void i(PopupWindow$OnDismissListener popupWindow$OnDismissListener) {
        this.k = popupWindow$OnDismissListener;
    }

    public void j(i$a i_a) {
        this.i = i_a;
        zw2 zw2Var = this.j;
        if (zw2Var != null) {
            zw2Var.d(i_a);
        }
    }

    public void k() {
        if (m()) {
            return;
        }
        uk5.a("MenuPopupHelper cannot be used without an anchor");
    }

    public final void l(int i, int i2, boolean z, boolean z2) {
        zw2 zw2VarC = c();
        zw2VarC.v(z2);
        if (z) {
            if ((ty1.a(this.g, va5.x(this.f)) & 7) == 5) {
                i -= this.f.getWidth();
            }
            zw2VarC.t(i);
            zw2VarC.w(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            zw2VarC.q(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        zw2VarC.m();
    }

    public boolean m() {
        if (d()) {
            return true;
        }
        if (this.f == null) {
            return false;
        }
        l(0, 0, false, false);
        return true;
    }

    public boolean n(int i, int i2) {
        if (d()) {
            return true;
        }
        if (this.f == null) {
            return false;
        }
        l(i, i2, true, true);
        return true;
    }

    public h(Context context, e eVar, View view, boolean z, int i) {
        this(context, eVar, view, z, i, 0);
    }
}
