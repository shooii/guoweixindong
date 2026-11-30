package androidx.appcompat.view.menu;

import android.R$id;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View$OnAttachStateChangeListener;
import android.view.View$OnKeyListener;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.ViewTreeObserver$OnGlobalLayoutListener;
import android.widget.AdapterView$OnItemClickListener;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow$OnDismissListener;
import android.widget.TextView;
import defpackage.ax2;
import defpackage.t04;
import defpackage.va5;
import defpackage.y14;
import defpackage.zw2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k extends zw2 implements PopupWindow$OnDismissListener, AdapterView$OnItemClickListener, i, View$OnKeyListener {
    public static final int v = y14.m;
    public final Context b;
    public final e c;
    public final d d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;
    public final ax2 i;
    public PopupWindow$OnDismissListener l;
    public View m;
    public View n;
    public i$a o;
    public ViewTreeObserver p;
    public boolean q;
    public boolean r;
    public int s;
    public boolean u;
    public final ViewTreeObserver$OnGlobalLayoutListener j = new k$a(this);
    public final View$OnAttachStateChangeListener k = new k$b(this);
    public int t = 0;

    public k(Context context, e eVar, View view, int i, int i2, boolean z) {
        this.b = context;
        this.c = eVar;
        this.e = z;
        this.d = new d(eVar, LayoutInflater.from(context), z, v);
        this.g = i;
        this.h = i2;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(t04.b));
        this.m = view;
        this.i = new ax2(context, null, i, i2);
        eVar.c(this, context);
    }

    @Override // defpackage.jh4
    public boolean a() {
        return !this.q && this.i.a();
    }

    @Override // androidx.appcompat.view.menu.i
    public void b(e eVar, boolean z) {
        if (eVar != this.c) {
            return;
        }
        dismiss();
        i$a i_a = this.o;
        if (i_a != null) {
            i_a.b(eVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public void d(i$a i_a) {
        this.o = i_a;
    }

    @Override // defpackage.jh4
    public void dismiss() {
        if (a()) {
            this.i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean e(l lVar) {
        if (lVar.hasVisibleItems()) {
            h hVar = new h(this.b, lVar, this.n, this.e, this.g, this.h);
            hVar.j(this.o);
            hVar.g(zw2.x(lVar));
            hVar.i(this.l);
            this.l = null;
            this.c.e(false);
            int iB = this.i.b();
            int iK = this.i.k();
            if ((Gravity.getAbsoluteGravity(this.t, va5.x(this.m)) & 7) == 5) {
                iB += this.m.getWidth();
            }
            if (hVar.n(iB, iK)) {
                i$a i_a = this.o;
                if (i_a == null) {
                    return true;
                }
                i_a.c(lVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.i
    public void f(boolean z) {
        this.r = false;
        d dVar = this.d;
        if (dVar != null) {
            dVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.i
    public boolean g() {
        return false;
    }

    @Override // defpackage.jh4
    public void m() {
        if (z()) {
            return;
        }
        uk5.a("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // defpackage.jh4
    public ListView o() {
        return this.i.o();
    }

    @Override // android.widget.PopupWindow$OnDismissListener
    public void onDismiss() {
        this.q = true;
        this.c.close();
        ViewTreeObserver viewTreeObserver = this.p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.p = this.n.getViewTreeObserver();
            }
            this.p.removeGlobalOnLayoutListener(this.j);
            this.p = null;
        }
        this.n.removeOnAttachStateChangeListener(this.k);
        PopupWindow$OnDismissListener popupWindow$OnDismissListener = this.l;
        if (popupWindow$OnDismissListener != null) {
            popupWindow$OnDismissListener.onDismiss();
        }
    }

    @Override // android.view.View$OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.zw2
    public void p(View view) {
        this.m = view;
    }

    @Override // defpackage.zw2
    public void r(boolean z) {
        this.d.d(z);
    }

    @Override // defpackage.zw2
    public void s(int i) {
        this.t = i;
    }

    @Override // defpackage.zw2
    public void t(int i) {
        this.i.d(i);
    }

    @Override // defpackage.zw2
    public void u(PopupWindow$OnDismissListener popupWindow$OnDismissListener) {
        this.l = popupWindow$OnDismissListener;
    }

    @Override // defpackage.zw2
    public void v(boolean z) {
        this.u = z;
    }

    @Override // defpackage.zw2
    public void w(int i) {
        this.i.h(i);
    }

    public final boolean z() {
        View view;
        if (a()) {
            return true;
        }
        if (this.q || (view = this.m) == null) {
            return false;
        }
        this.n = view;
        this.i.K(this);
        this.i.L(this);
        this.i.J(true);
        View view2 = this.n;
        boolean z = this.p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.p = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.j);
        }
        view2.addOnAttachStateChangeListener(this.k);
        this.i.D(view2);
        this.i.G(this.t);
        if (!this.r) {
            this.s = zw2.n(this.d, null, this.b, this.f);
            this.r = true;
        }
        this.i.F(this.s);
        this.i.I(2);
        this.i.H(l());
        this.i.m();
        ListView listViewO = this.i.o();
        listViewO.setOnKeyListener(this);
        if (this.u && this.c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.b).inflate(y14.l, (ViewGroup) listViewO, false);
            TextView textView = (TextView) frameLayout.findViewById(R$id.title);
            if (textView != null) {
                textView.setText(this.c.x());
            }
            frameLayout.setEnabled(false);
            listViewO.addHeaderView(frameLayout, null, false);
        }
        this.i.l(this.d);
        this.i.m();
        return true;
    }

    @Override // defpackage.zw2
    public void j(e eVar) {
    }
}
