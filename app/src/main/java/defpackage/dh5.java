package defpackage;

import android.R$id;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionBarOverlayLayout$d;
import androidx.appcompat.widget.Toolbar;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dh5 extends l2 implements ActionBarOverlayLayout$d {
    public static final Interpolator D = new AccelerateInterpolator();
    public static final Interpolator E = new DecelerateInterpolator();
    public Context a;
    public Context b;
    public Activity c;
    public ActionBarOverlayLayout d;
    public ActionBarContainer e;
    public pp0 f;
    public ActionBarContextView g;
    public View h;
    public boolean k;
    public dh5$d l;
    public p2 m;
    public p2$a n;
    public boolean o;
    public boolean q;
    public boolean t;
    public boolean u;
    public boolean v;
    public zb5 x;
    public boolean y;
    public boolean z;
    public ArrayList i = new ArrayList();
    public int j = -1;
    public ArrayList p = new ArrayList();
    public int r = 0;
    public boolean s = true;
    public boolean w = true;
    public final ac5 A = new dh5$a(this);
    public final ac5 B = new dh5$b(this);
    public final cc5 C = new dh5$c(this);

    public dh5(Activity activity, boolean z) {
        this.c = activity;
        View decorView = activity.getWindow().getDecorView();
        C(decorView);
        if (z) {
            return;
        }
        this.h = decorView.findViewById(R$id.content);
    }

    public static boolean v(boolean z, boolean z2, boolean z3) {
        if (z3) {
            return true;
        }
        return (z || z2) ? false : true;
    }

    public int A() {
        return this.f.j();
    }

    public final void B() {
        if (this.v) {
            this.v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            L(false);
        }
    }

    public final void C(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(i14.p);
        this.d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f = z(view.findViewById(i14.a));
        this.g = (ActionBarContextView) view.findViewById(i14.f);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(i14.c);
        this.e = actionBarContainer;
        pp0 pp0Var = this.f;
        if (pp0Var == null || this.g == null || actionBarContainer == null) {
            uk5.a(getClass().getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        this.a = pp0Var.getContext();
        boolean z = (this.f.s() & 4) != 0;
        if (z) {
            this.k = true;
        }
        n2 n2VarB = n2.b(this.a);
        I(n2VarB.a() || z);
        G(n2VarB.e());
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, a34.a, k04.c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(a34.k, false)) {
            H(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(a34.i, 0);
        if (dimensionPixelSize != 0) {
            F(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public void D(boolean z) {
        E(z ? 4 : 0, 4);
    }

    public void E(int i, int i2) {
        int iS = this.f.s();
        if ((i2 & 4) != 0) {
            this.k = true;
        }
        this.f.i((i & i2) | ((~i2) & iS));
    }

    public void F(float f) {
        va5.j0(this.e, f);
    }

    public final void G(boolean z) {
        this.q = z;
        if (z) {
            this.e.setTabContainer(null);
            this.f.p(null);
        } else {
            this.f.p(null);
            this.e.setTabContainer(null);
        }
        boolean z2 = false;
        boolean z3 = A() == 2;
        this.f.n(!this.q && z3);
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (!this.q && z3) {
            z2 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z2);
    }

    public void H(boolean z) {
        if (z && !this.d.w()) {
            uk5.a("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        } else {
            this.z = z;
            this.d.setHideOnContentScrollEnabled(z);
        }
    }

    public void I(boolean z) {
        this.f.l(z);
    }

    public final boolean J() {
        return va5.O(this.e);
    }

    public final void K() {
        if (this.v) {
            return;
        }
        this.v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        L(false);
    }

    public final void L(boolean z) {
        boolean zV = v(this.t, this.u, this.v);
        boolean z2 = this.w;
        if (zV) {
            if (z2) {
                return;
            }
            this.w = true;
            y(z);
            return;
        }
        if (z2) {
            this.w = false;
            x(z);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout$d
    public void a() {
        if (this.u) {
            this.u = false;
            L(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout$d
    public void c(boolean z) {
        this.s = z;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout$d
    public void d() {
        if (this.u) {
            return;
        }
        this.u = true;
        L(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout$d
    public void e() {
        zb5 zb5Var = this.x;
        if (zb5Var != null) {
            zb5Var.a();
            this.x = null;
        }
    }

    @Override // defpackage.l2
    public boolean g() {
        pp0 pp0Var = this.f;
        if (pp0Var == null || !pp0Var.h()) {
            return false;
        }
        this.f.collapseActionView();
        return true;
    }

    @Override // defpackage.l2
    public void h(boolean z) {
        if (z == this.o) {
            return;
        }
        this.o = z;
        if (this.p.size() <= 0) {
            return;
        }
        ch5.a(this.p.get(0));
        throw null;
    }

    @Override // defpackage.l2
    public int i() {
        return this.f.s();
    }

    @Override // defpackage.l2
    public Context j() {
        Context context = this.b;
        if (context != null) {
            return context;
        }
        TypedValue typedValue = new TypedValue();
        this.a.getTheme().resolveAttribute(k04.e, typedValue, true);
        int i = typedValue.resourceId;
        if (i != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(this.a, i);
            this.b = contextThemeWrapper;
            return contextThemeWrapper;
        }
        Context context2 = this.a;
        this.b = context2;
        return context2;
    }

    @Override // defpackage.l2
    public void l(Configuration configuration) {
        G(n2.b(this.a).e());
    }

    @Override // defpackage.l2
    public boolean n(int i, KeyEvent keyEvent) {
        Menu menuE;
        dh5$d dh5_d = this.l;
        if (dh5_d == null || (menuE = dh5_d.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i, keyEvent, 0);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout$d
    public void onWindowVisibilityChanged(int i) {
        this.r = i;
    }

    @Override // defpackage.l2
    public void q(boolean z) {
        if (this.k) {
            return;
        }
        D(z);
    }

    @Override // defpackage.l2
    public void r(boolean z) {
        zb5 zb5Var;
        this.y = z;
        if (z || (zb5Var = this.x) == null) {
            return;
        }
        zb5Var.a();
    }

    @Override // defpackage.l2
    public void s(CharSequence charSequence) {
        this.f.setWindowTitle(charSequence);
    }

    @Override // defpackage.l2
    public p2 t(p2$a p2_a) {
        dh5$d dh5_d = this.l;
        if (dh5_d != null) {
            dh5_d.c();
        }
        this.d.setHideOnContentScrollEnabled(false);
        this.g.k();
        dh5$d dh5_d2 = new dh5$d(this, this.g.getContext(), p2_a);
        if (!dh5_d2.t()) {
            return null;
        }
        this.l = dh5_d2;
        dh5_d2.k();
        this.g.h(dh5_d2);
        u(true);
        return dh5_d2;
    }

    public void u(boolean z) {
        yb5 yb5VarF;
        yb5 yb5VarF2;
        if (z) {
            K();
        } else {
            B();
        }
        if (!J()) {
            pp0 pp0Var = this.f;
            if (z) {
                pp0Var.r(4);
                this.g.setVisibility(0);
                return;
            } else {
                pp0Var.r(0);
                this.g.setVisibility(8);
                return;
            }
        }
        pp0 pp0Var2 = this.f;
        if (z) {
            yb5VarF = pp0Var2.k(4, 100L);
            yb5VarF2 = this.g.f(0, 200L);
        } else {
            yb5 yb5VarK = pp0Var2.k(0, 200L);
            yb5VarF = this.g.f(8, 100L);
            yb5VarF2 = yb5VarK;
        }
        zb5 zb5Var = new zb5();
        zb5Var.d(yb5VarF, yb5VarF2);
        zb5Var.h();
    }

    public void w() {
        p2$a p2_a = this.n;
        if (p2_a != null) {
            p2_a.b(this.m);
            this.m = null;
            this.n = null;
        }
    }

    public void x(boolean z) {
        View view;
        zb5 zb5Var = this.x;
        if (zb5Var != null) {
            zb5Var.a();
        }
        if (this.r != 0 || (!this.y && !z)) {
            this.A.b(null);
            return;
        }
        this.e.setAlpha(1.0f);
        this.e.setTransitioning(true);
        zb5 zb5Var2 = new zb5();
        float f = -this.e.getHeight();
        if (z) {
            int[] iArr = {0, 0};
            this.e.getLocationInWindow(iArr);
            f -= iArr[1];
        }
        yb5 yb5VarL = va5.e(this.e).l(f);
        yb5VarL.j(this.C);
        zb5Var2.c(yb5VarL);
        if (this.s && (view = this.h) != null) {
            zb5Var2.c(va5.e(view).l(f));
        }
        zb5Var2.f(D);
        zb5Var2.e(250L);
        zb5Var2.g(this.A);
        this.x = zb5Var2;
        zb5Var2.h();
    }

    public void y(boolean z) {
        View view;
        View view2;
        zb5 zb5Var = this.x;
        if (zb5Var != null) {
            zb5Var.a();
        }
        this.e.setVisibility(0);
        if (this.r == 0 && (this.y || z)) {
            this.e.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            float f = -this.e.getHeight();
            if (z) {
                int[] iArr = {0, 0};
                this.e.getLocationInWindow(iArr);
                f -= iArr[1];
            }
            this.e.setTranslationY(f);
            zb5 zb5Var2 = new zb5();
            yb5 yb5VarL = va5.e(this.e).l(BitmapDescriptorFactory.HUE_RED);
            yb5VarL.j(this.C);
            zb5Var2.c(yb5VarL);
            if (this.s && (view2 = this.h) != null) {
                view2.setTranslationY(f);
                zb5Var2.c(va5.e(this.h).l(BitmapDescriptorFactory.HUE_RED));
            }
            zb5Var2.f(E);
            zb5Var2.e(250L);
            zb5Var2.g(this.B);
            this.x = zb5Var2;
            zb5Var2.h();
        } else {
            this.e.setAlpha(1.0f);
            this.e.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            if (this.s && (view = this.h) != null) {
                view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            }
            this.B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            va5.a0(actionBarOverlayLayout);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final pp0 z(View view) {
        if (view instanceof pp0) {
            return (pp0) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of ".concat(view != 0 ? view.getClass().getSimpleName() : "null"));
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout$d
    public void b() {
    }

    public dh5(Dialog dialog) {
        C(dialog.getWindow().getDecorView());
    }
}
