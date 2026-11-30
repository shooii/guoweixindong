package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewParent;
import android.view.Window$Callback;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.i$a;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.a34;
import defpackage.i14;
import defpackage.ic;
import defpackage.j24;
import defpackage.k04;
import defpackage.pp0;
import defpackage.tz4;
import defpackage.va5;
import defpackage.yb5;
import defpackage.z04;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d implements pp0 {
    public Toolbar a;
    public int b;
    public View c;
    public View d;
    public Drawable e;
    public Drawable f;
    public Drawable g;
    public boolean h;
    public CharSequence i;
    public CharSequence j;
    public CharSequence k;
    public Window$Callback l;
    public boolean m;
    public a n;
    public int o;
    public int p;
    public Drawable q;

    public d(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.o = 0;
        this.p = 0;
        this.a = toolbar;
        this.i = toolbar.getTitle();
        this.j = toolbar.getSubtitle();
        this.h = this.i != null;
        this.g = toolbar.getNavigationIcon();
        tz4 tz4VarU = tz4.u(toolbar.getContext(), null, a34.a, k04.c, 0);
        this.q = tz4VarU.f(a34.l);
        if (z) {
            CharSequence charSequenceO = tz4VarU.o(a34.r);
            if (!TextUtils.isEmpty(charSequenceO)) {
                C(charSequenceO);
            }
            CharSequence charSequenceO2 = tz4VarU.o(a34.p);
            if (!TextUtils.isEmpty(charSequenceO2)) {
                B(charSequenceO2);
            }
            Drawable drawableF = tz4VarU.f(a34.n);
            if (drawableF != null) {
                x(drawableF);
            }
            Drawable drawableF2 = tz4VarU.f(a34.m);
            if (drawableF2 != null) {
                setIcon(drawableF2);
            }
            if (this.g == null && (drawable = this.q) != null) {
                A(drawable);
            }
            i(tz4VarU.j(a34.h, 0));
            int iM = tz4VarU.m(a34.g, 0);
            if (iM != 0) {
                v(LayoutInflater.from(this.a.getContext()).inflate(iM, (ViewGroup) this.a, false));
                i(this.b | 16);
            }
            int iL = tz4VarU.l(a34.j, 0);
            if (iL > 0) {
                ViewGroup$LayoutParams layoutParams = this.a.getLayoutParams();
                layoutParams.height = iL;
                this.a.setLayoutParams(layoutParams);
            }
            int iD = tz4VarU.d(a34.f, -1);
            int iD2 = tz4VarU.d(a34.e, -1);
            if (iD >= 0 || iD2 >= 0) {
                this.a.L(Math.max(iD, 0), Math.max(iD2, 0));
            }
            int iM2 = tz4VarU.m(a34.s, 0);
            if (iM2 != 0) {
                Toolbar toolbar2 = this.a;
                toolbar2.O(toolbar2.getContext(), iM2);
            }
            int iM3 = tz4VarU.m(a34.q, 0);
            if (iM3 != 0) {
                Toolbar toolbar3 = this.a;
                toolbar3.N(toolbar3.getContext(), iM3);
            }
            int iM4 = tz4VarU.m(a34.o, 0);
            if (iM4 != 0) {
                this.a.setPopupTheme(iM4);
            }
        } else {
            this.b = u();
        }
        tz4VarU.v();
        w(i);
        this.k = this.a.getNavigationContentDescription();
        this.a.setNavigationOnClickListener(new d$a(this));
    }

    public void A(Drawable drawable) {
        this.g = drawable;
        F();
    }

    public void B(CharSequence charSequence) {
        this.j = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setSubtitle(charSequence);
        }
    }

    public void C(CharSequence charSequence) {
        this.h = true;
        D(charSequence);
    }

    public final void D(CharSequence charSequence) {
        this.i = charSequence;
        if ((this.b & 8) != 0) {
            this.a.setTitle(charSequence);
            if (this.h) {
                va5.e0(this.a.getRootView(), charSequence);
            }
        }
    }

    public final void E() {
        if ((this.b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.k);
            Toolbar toolbar = this.a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.p);
            } else {
                toolbar.setNavigationContentDescription(this.k);
            }
        }
    }

    public final void F() {
        int i = this.b & 4;
        Toolbar toolbar = this.a;
        if (i == 0) {
            toolbar.setNavigationIcon((Drawable) null);
            return;
        }
        Drawable drawable = this.g;
        if (drawable == null) {
            drawable = this.q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    public final void G() {
        Drawable drawable;
        int i = this.b;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f) == null) {
            drawable = this.e;
        }
        this.a.setLogo(drawable);
    }

    @Override // defpackage.pp0
    public boolean a() {
        return this.a.e();
    }

    @Override // defpackage.pp0
    public boolean b() {
        return this.a.y();
    }

    @Override // defpackage.pp0
    public boolean c() {
        return this.a.R();
    }

    @Override // defpackage.pp0
    public void collapseActionView() {
        this.a.f();
    }

    @Override // defpackage.pp0
    public void d(Menu menu, i$a i_a) {
        if (this.n == null) {
            a aVar = new a(this.a.getContext());
            this.n = aVar;
            aVar.p(i14.g);
        }
        this.n.d(i_a);
        this.a.M((e) menu, this.n);
    }

    @Override // defpackage.pp0
    public boolean e() {
        return this.a.D();
    }

    @Override // defpackage.pp0
    public void f() {
        this.m = true;
    }

    @Override // defpackage.pp0
    public boolean g() {
        return this.a.C();
    }

    @Override // defpackage.pp0
    public Context getContext() {
        return this.a.getContext();
    }

    @Override // defpackage.pp0
    public CharSequence getTitle() {
        return this.a.getTitle();
    }

    @Override // defpackage.pp0
    public boolean h() {
        return this.a.x();
    }

    @Override // defpackage.pp0
    public void i(int i) {
        View view;
        int i2 = this.b ^ i;
        this.b = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    E();
                }
                F();
            }
            if ((i2 & 3) != 0) {
                G();
            }
            if ((i2 & 8) != 0) {
                int i3 = i & 8;
                Toolbar toolbar = this.a;
                if (i3 != 0) {
                    toolbar.setTitle(this.i);
                    this.a.setSubtitle(this.j);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    this.a.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.d) == null) {
                return;
            }
            int i4 = i & 16;
            Toolbar toolbar2 = this.a;
            if (i4 != 0) {
                toolbar2.addView(view);
            } else {
                toolbar2.removeView(view);
            }
        }
    }

    @Override // defpackage.pp0
    public int j() {
        return this.o;
    }

    @Override // defpackage.pp0
    public yb5 k(int i, long j) {
        return va5.e(this.a).b(i == 0 ? 1.0f : BitmapDescriptorFactory.HUE_RED).e(j).g(new d$b(this, i));
    }

    @Override // defpackage.pp0
    public void n(boolean z) {
        this.a.setCollapsible(z);
    }

    @Override // defpackage.pp0
    public void o() {
        this.a.g();
    }

    @Override // defpackage.pp0
    public void p(c cVar) {
        View view = this.c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.a;
            if (parent == toolbar) {
                toolbar.removeView(this.c);
            }
        }
        this.c = cVar;
    }

    @Override // defpackage.pp0
    public void q(int i) {
        x(i != 0 ? ic.b(getContext(), i) : null);
    }

    @Override // defpackage.pp0
    public void r(int i) {
        this.a.setVisibility(i);
    }

    @Override // defpackage.pp0
    public int s() {
        return this.b;
    }

    @Override // defpackage.pp0
    public void setIcon(int i) {
        setIcon(i != 0 ? ic.b(getContext(), i) : null);
    }

    @Override // defpackage.pp0
    public void setWindowCallback(Window$Callback window$Callback) {
        this.l = window$Callback;
    }

    @Override // defpackage.pp0
    public void setWindowTitle(CharSequence charSequence) {
        if (this.h) {
            return;
        }
        D(charSequence);
    }

    public final int u() {
        if (this.a.getNavigationIcon() == null) {
            return 11;
        }
        this.q = this.a.getNavigationIcon();
        return 15;
    }

    public void v(View view) {
        View view2 = this.d;
        if (view2 != null && (this.b & 16) != 0) {
            this.a.removeView(view2);
        }
        this.d = view;
        if (view == null || (this.b & 16) == 0) {
            return;
        }
        this.a.addView(view);
    }

    public void w(int i) {
        if (i == this.p) {
            return;
        }
        this.p = i;
        if (TextUtils.isEmpty(this.a.getNavigationContentDescription())) {
            y(this.p);
        }
    }

    public void x(Drawable drawable) {
        this.f = drawable;
        G();
    }

    public void y(int i) {
        z(i == 0 ? null : getContext().getString(i));
    }

    public void z(CharSequence charSequence) {
        this.k = charSequence;
        E();
    }

    @Override // defpackage.pp0
    public void setIcon(Drawable drawable) {
        this.e = drawable;
        G();
    }

    @Override // defpackage.pp0
    public void m() {
    }

    @Override // defpackage.pp0
    public void t() {
    }

    @Override // defpackage.pp0
    public void l(boolean z) {
    }

    public d(Toolbar toolbar, boolean z) {
        this(toolbar, z, j24.a, z04.n);
    }
}
